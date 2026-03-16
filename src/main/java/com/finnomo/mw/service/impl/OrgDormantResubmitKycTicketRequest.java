package com.finnomo.mw.service.impl;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.constants.EngagementConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.CustomerKyc;
import com.finnomo.mw.core.model.CustomerKyc.KycStatus;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.OrgSubKYC;
import com.finnomo.mw.core.model.UserDetail;
import com.finnomo.mw.core.repo.AgentDetailRepository;
import com.finnomo.mw.core.repo.CustomerAuthRepository;
import com.finnomo.mw.core.repo.CustomerKycRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.core.repo.OrgSubKycRepository;
import com.finnomo.mw.core.repo.UserDetailRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.CustomerAuth;
import com.finnomo.mw.dto.DormancyHistory;
import com.finnomo.mw.dto.MerchantCoreMasterData;
import com.finnomo.mw.dto.QueueDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.enums.Channel;
import com.finnomo.mw.enums.LockEventType;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.model.LockingGrid;
import com.finnomo.mw.mw.repo.LockingGridRepository;
import com.finnomo.mw.service.NotificationService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.DateUtility;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OrgDormantResubmitKycTicketRequest implements TicketRequest {

	@Autowired
	private CustomerKycRepository customerKycRepository;

	@Autowired
	private OrgSubKycRepository orgSubKycRepository;

	@Autowired
	private WebClientUtility webClient;

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Autowired
	private EventLockService eventLockService;

	@Autowired
	private CustomerProfileRepository customerProfileRepository;

	@Autowired
	private AgentDetailRepository agentDetailRepository;

	@Autowired
	private Producer producer;

	@Autowired
	private NotificationService notificationService;

	@Autowired
	private LockingGridRepository lockingGridRepository;

	@Autowired
	private CustomerAuthRepository authRepository;

	@Autowired
	private UserDetailRepository userDetailRepository;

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
		// mo engage
		Map<String, String> dataMap = new HashMap<>();
		dataMap.put("type", "DORMANCY_RESUBMIT_ORG");

		if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())
				&& CollectionUtils.isEmpty(agentActionDto.getFailedOrgSubTypes())) {
			log.info("not mentioned the failed orgSubTypes for ticketId: {}, since rejected",
					agentActionDto.getTicketId());
			throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}
		List<OrgSubKYC> orgSubKYCs = orgSubKycRepository.findAllByCustomerKycId(customerKyc.getKycDetailsId());
		ValidatorUtility.isNotNull(orgSubKYCs, ResponseCodeConstants.INVALID_REQUEST_CODE);

		customerKyc.setKycTicketId(String.valueOf(agentActionDto.getTicketId()));
		ResponseDTO responseDTO = null;

		Map<String, Object> additionalFields = new HashMap<>();
		additionalFields.put(EngagementConstants.DATE_TIME, DateUtility.notificationDateTime());
		additionalFields.put(EngagementConstants.FIRST_NAME, customerProfile.getFirstName());

		QueueDTO queueDTO = QueueDTO.builder().lang(customerProfile.getAppLanguage()).build();

		if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			dataMap.put("review_outcome", ApprovalStatus.APPROVED.name());
			customerKyc.setKycStatus(KycStatus.SUCCESS);
			orgSubKYCs.forEach(s -> s.setSubKycStatus(KycStatus.SUCCESS));
			// deleting locking grids for dormant customers
			List<LockingGrid> lockingGrids = lockingGridRepository
					.findAllByCustomerIdOrderByCreationTimestampDesc(customerKyc.getCustomerId());
			if (!CollectionUtils.isEmpty(lockingGrids)) {
				log.info("deleting locking grids for customerId in case of dormant: {}", customerKyc.getCustomerId());
				eventLockService.unlockByEvent(request, customerKyc.getCustomerId(), null, LockEventType.DORMIAT, null,
						null);
				eventLockService.unlockByEvent(request, customerKyc.getCustomerId(), null, LockEventType.CR_EXTENDED, null,
						null);

				List<UserDetail> userDetails = userDetailRepository.findAllByCustomerId(customerKyc.getCustomerId());
				if (CollectionUtils.isEmpty(userDetails)) {
					log.info("no user details found for customerId: {}", customerKyc.getCustomerId());
					return responseDTOBuilder.build(ResponseCodeConstants.PROFILE_DOES_NOT_EXISTS);
				}
				List<CustomerAuth> auths = authRepository.findAllByUserDetailIdIn(
						userDetails.stream().map(UserDetail::getUserDetailId).collect(Collectors.toList()));
				if (CollectionUtils.isEmpty(auths)) {
					log.info("no auths found for customerId: {}", customerKyc.getCustomerId());
					return responseDTOBuilder.build(ResponseCodeConstants.PROFILE_DOES_NOT_EXISTS);
				}
				if (CollectionUtils.isEmpty(auths)) {
					log.info("No auths found for customerId: {}", customerKyc.getCustomerId().toString());
				} else {
					log.info("Locking dormant customer auths for customerId: {}",
							customerKyc.getCustomerId().toString());
					for (CustomerAuth auth : auths) {
						Map<String, Object> authUpdates = new HashMap<>();
						authUpdates.put(CustomerAuthRepository.IS_ENABLED, true);
						authUpdates.put(CustomerAuthRepository.FAILED_ATTEMPT_COUNTER, 0);
						authUpdates.put(CustomerAuthRepository.TEMP_LOCK_TIME, null);
						authUpdates.put(CustomerAuthRepository.TEMP_LOCK_COUNT, 0);
						authUpdates.put(CustomerAuthRepository.PERM_LOCK_TIME, null);
						authUpdates.put(CustomerAuthRepository.ACC_LOCK_TYPE, null);
						authRepository.update(authUpdates, auth.getCustomerAuthId());
						log.info("auth updated for userDetailId: {}", auth.getUserDetailId());
						log.info("deleting token for userDetailId: {}", auth.getUserDetailId());
						webClient.logout(auth.getUserDetailId());
						log.info("token deleted for userDetailId: {}", auth.getUserDetailId());
					}
					log.info("Dormant customer auths updated for customerId: {}",
							customerKyc.getCustomerId().toString());
					DormancyHistory dormancyHistory = DormancyHistory.builder()
							.customerId(customerKyc.getCustomerId())
							.channel(Channel.WEB)
							.agentId(agentActionDto.getAgentId())
							.agentName(agentActionDto.getAgentDetail().getAgentName())
							.reactivationDate(new Timestamp(System.currentTimeMillis())).build();
					webClient.updateDormancyHistory(request, dormancyHistory);
				}
			}
			String correlationId = utility.getCorrelationIdForNextCall("ticketing");
			notificationService.pushDormancyEventToMoEngage(correlationId, customerId, null, "ACTIVE");
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.KYC_UPDATED_SUCCESSFULLY);
			queueDTO.setCodeConstant(EngagementConstants.ORGANIZATION_DORMANT_UNLOCKED);
			queueDTO.setAdditionalFields(Map.of("dormancyDays", kycDormantAccDayCount.toString()));
		} else if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {
			dataMap.put("review_outcome", ApprovalStatus.REJECTED.name());
			dataMap.put("failure_reason", agentActionDto.getApproveReason());
			dataMap.put("reject_stage", "Manual_review");
			dataMap.put("rejection_reason", agentActionDto.getApproveReason());
			log.info("starting to push transition event for Registration_Rejected");
			notificationService.pushTransitionEvent(ApplicationConstants.Registration_Rejected, customerProfile, null,
					customerId, dataMap);
			log.info("transition event pushed successfully for Registration_Rejected");
			customerKyc.setKycStatus(KycStatus.FAILURE);
			orgSubKYCs.forEach(sub -> {
				if (agentActionDto.getFailedOrgSubTypes().contains(sub.getSubKycType())) {
					sub.setSubKycStatus(KycStatus.FAILURE);
				} else {
					sub.setSubKycStatus(KycStatus.SUCCESS);
					sub.setIsActive(Boolean.TRUE);
				}
			});

			eventLockService.lockByEvent(request, customerId, customerProfile.getMobile(), LockEventType.KYC_REJECTED,
					null, customerKyc.getKycStatus());
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.KYC_REJECTED_SUCCESSFULLY);
			queueDTO.setCodeConstant(EngagementConstants.ORG_KYC_REJECT);
			additionalFields.put(EngagementConstants.REJECTION_REASON, agentActionDto.getApproveReason());
		} else {
			log.info("approvedStatus is neither Success not Failure");
			throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}

		MerchantCoreMasterData masterData = MerchantCoreMasterData.builder().customerKyc(customerKyc)
				.orgSubKycList(orgSubKYCs).build();

		queueDTO.setAdditionalFields(additionalFields);

		AgentDetail adminAgentDetail = agentDetailRepository.findAdminAgent(customerId);
		if (adminAgentDetail != null) {
			log.info("admin agent found for customerId: {}", customerId);
			queueDTO.setAgentId(adminAgentDetail.getAgentDetailId());
			additionalFields.put(EngagementConstants.AGENT_NAME, adminAgentDetail.getAgentName());
		} else {
			additionalFields.put(EngagementConstants.AGENT_NAME, "");
		}

		webClient.saveCore(CoreConstants.SAVE_MERCHANT, masterData, MerchantCoreMasterData.class);
		producer.sendEmailAndSmsToTopic(queueDTO);
		// mo engage
		log.info("starting to push transition event for Manual_Kyc_Review");
		notificationService.pushTransitionEvent(ApplicationConstants.Slab_Kyc_Review, customerProfile, null, customerId,
				dataMap);
		log.info("transition event pushed successfully for Manual_Kyc_Review");
		return responseDTO;
	}

	@Override
	public String getAgentModule() {
		return "DORMANCY_RESUBMIT_ORG";
	}
}
