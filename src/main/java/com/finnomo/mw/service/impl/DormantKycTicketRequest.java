package com.finnomo.mw.service.impl;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.EngagementConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.CustomerKyc;
import com.finnomo.mw.core.model.CustomerKyc.KycStatus;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.UserDetail;
import com.finnomo.mw.core.repo.AgentDetailRepository;
import com.finnomo.mw.core.repo.CustomerAuthRepository;
import com.finnomo.mw.core.repo.CustomerKycRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.core.repo.UserDetailRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.CustomerAuth;
import com.finnomo.mw.dto.DormancyHistory;
import com.finnomo.mw.dto.OcrJourney;
import com.finnomo.mw.dto.QueueDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.enums.Channel;
import com.finnomo.mw.enums.LockEventType;
import com.finnomo.mw.enums.OcrAction;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.service.NotificationService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class DormantKycTicketRequest implements TicketRequest {

    @Autowired
    private CustomerKycRepository customerKycRepository;
    @Autowired
    private ResponseDTOBuilder responseDTOBuilder;
    @Autowired
    private EventLockService eventLockService;
    @Autowired
    private CustomerProfileRepository customerProfileRepository;
    @Autowired
    private NotificationService notificationService;
    @Autowired
    private UserDetailRepository userDetailRepository;
    @Autowired
    private CustomerAuthRepository customerAuthRepository;
    @Autowired
    private EventLockService eventLockSevice;
    @Autowired
    private WebClientUtility webClient;
    @Autowired
    private AgentDetailRepository agentDetailRepository;
    @Autowired
    private Utility utility;

    @Autowired
    private Producer producer;
    @Override
    public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
        Long customerId = getCustomerId(agentActionDto);
        CustomerKyc newKyc = customerKycRepository
                .findFirstByCustomerIdAndIsEnabledOrderByCreationDateTimeDesc(customerId, Boolean.TRUE);
        ValidatorUtility.isNotNull(newKyc, ResponseCodeConstants.NO_DATA_FOUND_CODE);
        log.info("Kyc validated");
        AgentDetail agentDetail = agentDetailRepository.findByAgentId(Long.parseLong(agentActionDto.getAgentId()));
        ValidatorUtility.isNotNull(agentDetail, ResponseCodeConstants.NO_DATA_FOUND_CODE);
        log.info("agentDetail found: {}", agentDetail);
        CustomerProfile customerProfile = customerProfileRepository.findByCustomerId(customerId);
        ValidatorUtility.isNotNull(customerProfile, ResponseCodeConstants.NO_DATA_FOUND_CODE);
        ResponseDTO responseDTO = null;
        Map<String, Object> kycUpdates = new HashMap<>();
        UserDetail userDetail = userDetailRepository.findFirstByCustomerId(customerProfile.getCustomerId());
        if (userDetail == null)
            return responseDTOBuilder.build(ResponseCodeConstants.PROFILE_DOES_NOT_EXISTS);
        CustomerAuth auth = customerAuthRepository.findByUserDetailId(userDetail.getUserDetailId());
        if (auth == null)
            return responseDTOBuilder.build(ResponseCodeConstants.PROFILE_DOES_NOT_EXISTS);
        if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
            log.info("dormant kyc ticket is approved, perform dormant kyc action");
            // uplock customer from dormant to active
            ResponseDTO accountUnlockResponse = accountUnlock(request, auth, customerId, LockEventType.DORMIAT);
            log.info("accountUnlockResponse : {}", accountUnlockResponse);
            if (Boolean.FALSE.equals(Utility.validateResponse(accountUnlockResponse))) {
                log.info("unable to unlock account.");
                return accountUnlockResponse;
            }
            log.info("account unlocked successfully.");
            newKyc.setKycStatus(KycStatus.SUCCESS);
            newKyc.setIsEnabled(Boolean.TRUE);
            log.info("saving new kyc with status : {}", newKyc.getKycStatus());
            newKyc = customerKycRepository.save(newKyc);
            log.info("saved new kyc with status : {}", newKyc.getKycStatus());
            eventLockSevice.unlockByEvent(request, Utility.getRequestId(request), customerId.toString(),
                    LockEventType.KYC_APPROVED,
                    null, null);
            eventLockSevice.unlockByEvent(request, Utility.getRequestId(request), customerId.toString(),
                    LockEventType.QID_EXTENDED,
                    null, null);
            log.info("dormant kyc action done");
            DormancyHistory dormancyHistory = DormancyHistory.builder()
                    .customerId(customerId)
                    .channel(Channel.WEB)
                    .agentId(agentActionDto.getAgentId())
                    .agentName(agentDetail.getAgentName())
                    .reactivationDate(new Timestamp(System.currentTimeMillis())).build();
            webClient.updateDormancyHistory(request, dormancyHistory);
            webClient.logout(userDetail.getUserDetailId());
            log.info("token deleted for userDetailId: {}", userDetail.getUserDetailId());
            String correlationId = utility.getCorrelationIdForNextCall("ticketing");
            notificationService.pushDormancyEventToMoEngage(correlationId, customerId,null,"ACTIVE");
            QueueDTO dormantUnlockNotificationDTO = QueueDTO.builder().customerId(customerId)
                    .codeConstant(EngagementConstants.CUSTOMER_DORMANT_UNLOCKED)
                    .build();
            log.info("sending notification for customer dormant unlocked: {}", dormantUnlockNotificationDTO);
            producer.sendEmailSmsInApp(dormantUnlockNotificationDTO);
            return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
        } else if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {

            log.info("checking for approvereason");
            if (agentActionDto.getApproveReason() != null
                    && (ApplicationConstants.DOCUMENT_REJECTED.equalsIgnoreCase(agentActionDto.getApproveReason())
                            || ApplicationConstants.SELFIE_EYEGAZE_REJECTED
                                    .equalsIgnoreCase(agentActionDto.getApproveReason()))) {
                log.info("its partial rejection, create an entry in ocr journey with reject reason : {}", agentActionDto.getApproveReason());
                OcrJourney ocrJourney = OcrJourney.builder()
                        .mobile(customerProfile.getMobile())
                        .action(OcrAction.DORMANT_KYC)
                        .kycRejectionReason(agentActionDto.getApproveReason())
                        .build();
                webClient.createOcrJourneyForKyc(ocrJourney);
            } else {
                log.info("its a complete rejection, logout user with userDetailId: {}", userDetail.getUserDetailId());
                webClient.logout(userDetail.getUserDetailId());
                log.info("token deleted for userDetailId: {}", userDetail.getUserDetailId());
                log.info("locking customer with customerId: {}", customerId);
                eventLockService.lockByEvent(request, customerId, customerProfile.getMobile(),
                        LockEventType.KYC_REJECTED,
                        newKyc.getKycStatus(), KycStatus.FAILURE);
                log.info("customer locked with customerId: {}", customerId);
            }
            log.info("approvedStatus is Failure");
            kycUpdates.put(CustomerKycRepository.KYC_STATUS, KycStatus.FAILURE);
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
        log.info("updating kyc with customerId: {} and kycUpdates: {}", customerId, kycUpdates);
        customerKycRepository.updateCustomerKyc(newKyc, kycUpdates);
        log.info("kyc updated with customerId: {} and kycUpdates: {}", customerId, kycUpdates);
        return responseDTO;
    }

    @Override
    public String getAgentModule() {
        return "DORMANCY_REACTIVATION";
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
        eventLockSevice.unlockByEvent(request, Utility.getRequestId(request), customerId.toString(),
                lockEventType,
                null, null);
        log.info("account unlocked from lock grid");
        return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
    }

}
