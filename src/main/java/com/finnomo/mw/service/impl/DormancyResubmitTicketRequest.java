package com.finnomo.mw.service.impl;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.EngagementConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.CustomerKyc;
import com.finnomo.mw.core.model.CustomerKyc.KycStatus;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.CustomerProfile.UserType;
import com.finnomo.mw.core.model.UserDetail;
import com.finnomo.mw.core.repo.CustomerAuthRepository;
import com.finnomo.mw.core.repo.CustomerKycRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.core.repo.UserDetailRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.CustomerAuth;
import com.finnomo.mw.dto.DormancyHistory;
import com.finnomo.mw.dto.QueueDTO;
import com.finnomo.mw.dto.QueueDTO.NotificationChannels;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.enums.Channel;
import com.finnomo.mw.enums.LockEventType;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.model.LockingGrid;
import com.finnomo.mw.service.NotificationService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class DormancyResubmitTicketRequest implements TicketRequest {

    @Autowired
    private CustomerKycRepository customerKycRepository;
    @Autowired
    private ResponseDTOBuilder responseDTOBuilder;
    @Autowired
    private EventLockService eventLockService;
    @Autowired
    private CustomerProfileRepository customerProfileRepository;
    @Autowired
    private WebClientUtility webClientUtility;
    @Autowired
    private NotificationService notificationService;
    @Autowired
    private Producer producer;
    @Autowired
    private UserDetailRepository userDetailRepository;
    @Autowired
    private CustomerAuthRepository customerAuthRepository;
    @Autowired
    private WebClientUtility webClient;
    @Autowired
    private Utility utility;
    @Value("${kyc.dormant.acct.day.count}")
    private Integer kycDormantAccDayCount;
    @Override
    public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
        Long customerId = getCustomerId(agentActionDto);
        CustomerKyc customerKyc = customerKycRepository
                .findFirstByCustomerIdAndIsEnabledOrderByCreationDateTimeDesc(customerId, Boolean.TRUE);
        ValidatorUtility.isNotNull(customerKyc, ResponseCodeConstants.NO_DATA_FOUND_CODE);
        log.info("Kyc validated");
        CustomerProfile customerProfile = customerProfileRepository.findByCustomerId(customerId);
        ValidatorUtility.isNotNull(customerProfile, ResponseCodeConstants.NO_DATA_FOUND_CODE);

        Map<String, Object> kycUpdates = new HashMap<>();
        ResponseDTO responseDTO = null;
        Map<String, String> dataMap = new HashMap<>();
        dataMap.put("type", "DORMANCY_RESUBMIT");
        UserDetail userDetail = userDetailRepository.findFirstByCustomerId(customerProfile.getCustomerId());
        if (userDetail == null)
            return responseDTOBuilder.build(ResponseCodeConstants.PROFILE_DOES_NOT_EXISTS);
        CustomerAuth auth = customerAuthRepository.findByUserDetailId(userDetail.getUserDetailId());
        if (auth == null)
            return responseDTOBuilder.build(ResponseCodeConstants.PROFILE_DOES_NOT_EXISTS);
        if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
            log.info("approvedStatus is Success");
            dataMap.put("status", LockingGrid.ProfileLock.ACTIVE.name());
            dataMap.put("review_outcome", ApprovalStatus.APPROVED.name());
            kycUpdates.put(CustomerKycRepository.KYC_STATUS, KycStatus.SUCCESS);
            kycUpdates.put(CustomerKycRepository.IS_ENABLED, Boolean.TRUE);

            eventLockService.unlockByEvent(request, customerId, customerProfile.getMobile(), LockEventType.KYC_APPROVED,
                    customerKyc.getKycStatus(), KycStatus.SUCCESS);
            eventLockService.unlockByEvent(request, customerId, customerProfile.getMobile(), LockEventType.QID_EXTENDED,
                    customerKyc.getKycStatus(), KycStatus.SUCCESS);
            ResponseDTO accountUnlockResponse = accountUnlock(request, auth, customerId, LockEventType.DORMIAT);
            log.info("accountUnlockResponse : {}", accountUnlockResponse);
            if (Boolean.FALSE.equals(Utility.validateResponse(accountUnlockResponse))) {
                log.info("unable to unlock account.");
                return accountUnlockResponse;
            }
            log.info("account unlocked successfully.");
            DormancyHistory dormancyHistory = DormancyHistory.builder()
                    .customerId(customerId)
                    .channel(Channel.WEB)
                    .agentId(agentActionDto.getAgentId())
                    .agentName(agentActionDto.getAgentDetail().getAgentName())
                    .reactivationDate(new Timestamp(System.currentTimeMillis())).build();
            webClient.updateDormancyHistory(request, dormancyHistory);
            webClientUtility.logout(userDetail.getUserDetailId());
            log.info("token deleted for userDetailId: {}", userDetail.getUserDetailId());
            String correlationId = utility.getCorrelationIdForNextCall("ticketing");
            notificationService.pushDormancyEventToMoEngage(correlationId, customerId, null, "ACTIVE");
            QueueDTO dormantUnlockNotificationDTO = QueueDTO.builder().customerId(customerId)
                    .codeConstant(EngagementConstants.CUSTOMER_DORMANT_UNLOCKED)
                    .additionalFields(Map.of("dormancyDays", kycDormantAccDayCount.toString()))
                    .build();
            log.info("sending notification for customer dormant unlocked: {}", dormantUnlockNotificationDTO);
            producer.sendEmailSmsInApp(dormantUnlockNotificationDTO);
            responseDTO = responseDTOBuilder.build(ResponseCodeConstants.KYC_UPDATED_SUCCESSFULLY);

        } else if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {

            log.info("approvedStatus is Failure");
            dataMap.put("status", LockingGrid.ProfileLock.INACTIVE_KYCREJECT.name());
            dataMap.put("review_outcome", ApprovalStatus.REJECTED.name());
            dataMap.put("failure_reason", agentActionDto.getApproveReason());
            dataMap.put("reject_stage", "Manual_review");
            dataMap.put("rejection_reason", agentActionDto.getApproveReason());
            log.info("locking customer with customerId: {}", customerId);
            eventLockService.lockByEvent(request, customerId, customerProfile.getMobile(), LockEventType.KYC_REJECTED,
                    customerKyc.getKycStatus(), KycStatus.FAILURE);
            log.info("customer locked with customerId: {}", customerId);
            kycUpdates.put(CustomerKycRepository.KYC_STATUS, KycStatus.FAILURE);
            webClientUtility.logout(userDetail.getUserDetailId());
            log.info("token deleted for userDetailId: {}", userDetail.getUserDetailId());
            responseDTO = responseDTOBuilder.build(ResponseCodeConstants.KYC_REJECTED_SUCCESSFULLY);
            QueueDTO dormantUnlockNotificationDTO = QueueDTO.builder().customerId(customerId)
                    .codeConstant(EngagementConstants.CUSTOMER_DORMANT_UNLOCK_REJECTED)
                    .additionalFields(Map.of(EngagementConstants.REJECTION_REASON, agentActionDto.getApproveReason()))
                    .build();
            log.info("sending notification for customer dormant unlocked: {}", dormantUnlockNotificationDTO);
            producer.sendEmailSmsInApp(dormantUnlockNotificationDTO);
        } else {
            log.info("approvedStatus is neither Success not Failure");
            throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
        }
        customerKyc = customerKycRepository.updateCustomerKyc(customerKyc, kycUpdates);
        if (customerProfile.getUserType().equals(UserType.ORGANIZATION)) {
            log.info("Sending in app notification for org id : {}", customerProfile.getCustomerId());
            sendSuccessCommunication(customerProfile, agentActionDto, customerKyc);
        }
        // mo engage
        log.info("starting to push transition event for Manual_Kyc_Review");
        notificationService.pushTransitionEvent(ApplicationConstants.Slab_Kyc_Review, customerProfile, null, customerId,
                dataMap);
        log.info("transition event pushed successfully for Manual_Kyc_Review");
        log.info("starting to push transition event for Account_Status_Update");
        notificationService.pushTransitionEvent(ApplicationConstants.Account_Status_Update, customerProfile, null,
                customerId, dataMap);
        log.info("transition event pushed successfully for Account_Status_Update");
        return responseDTO;
    }

    private void sendSuccessCommunication(CustomerProfile customerProfile, AgentActionDto agentActionDto,
            CustomerKyc customerKyc) {
        try {
            log.info("Sending success kyc approval notification to org id : {}", customerProfile.getCustomerId());
            Map<String, Object> notificationMap = new HashMap<>();
            notificationMap.put(EngagementConstants.ORGANIZATION_NAME, customerProfile.getFirstName());
            notificationMap.put(EngagementConstants.KYC_EXPIRY, customerKyc.getRidExpiryDate());
            notificationMap.put(EngagementConstants.KYC_STATUS_REASON, agentActionDto.getApproveReason());
            QueueDTO notification = QueueDTO.builder().customerId(customerProfile.getCustomerId())
                    .lang(customerProfile.getAppLanguage() != null ? customerProfile.getAppLanguage() : "en")
                    .notificationChannel(NotificationChannels.INAPP).additionalFields(notificationMap)
                    .build();
            if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
                notification.setCodeConstant(EngagementConstants.KYC_RESUBMIT_APPROVED);
            } else {
                notification.setCodeConstant(EngagementConstants.KYC_RESUBMIT_REJECTED);
            }
            producer.sendEmailAndSmsToTopic(notification);
            log.info("Notification queued in kafka");
        } catch (Exception e) {
            log.error("Error while putting notification in kafka : {}", e.getMessage());
        }
    }

    @Override
    public String getAgentModule() {
        return "DORMANCY_RESUBMIT";
    }

    public ResponseDTO accountUnlock(HttpServletRequest request, CustomerAuth auth, Long customerId,
            LockEventType lockEventType) {
        // unlock account
        Map<String, Object> updateParamMap = new HashMap<>();
        updateParamMap.put(CustomerAuthRepository.IS_ENABLED, true);
        updateParamMap.put(CustomerAuthRepository.FAILED_ATTEMPT_COUNTER, 0);
        updateParamMap.put(CustomerAuthRepository.TEMP_LOCK_TIME, null);
        updateParamMap.put(CustomerAuthRepository.TEMP_LOCK_COUNT, 0);
        updateParamMap.put(CustomerAuthRepository.PERM_LOCK_TIME, null);
        updateParamMap.put(CustomerAuthRepository.ACC_LOCK_TYPE, null);
        log.info("updateParamMap : {}", updateParamMap);
        customerAuthRepository.update(updateParamMap, auth.getCustomerAuthId());
        log.info("customerAuth updated: {}", auth);
        eventLockService.unlockByEvent(request, customerId, null, LockEventType.DORMIAT, null,
						null);
        log.info("account unlocked from lock grid");
        return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
    }

}