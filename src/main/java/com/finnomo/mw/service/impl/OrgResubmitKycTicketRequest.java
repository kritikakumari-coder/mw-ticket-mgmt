package com.finnomo.mw.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.constants.EngagementConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.CustomerKyc;
import com.finnomo.mw.core.model.CustomerKyc.KycStatus;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.OrgSubKYC;
import com.finnomo.mw.core.repo.AgentDetailRepository;
import com.finnomo.mw.core.repo.CustomerKycRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.core.repo.OrgSubKycRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.MerchantCoreMasterData;
import com.finnomo.mw.dto.NotificationMessageLogger;
import com.finnomo.mw.dto.QueueDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.enums.ClickAction;
import com.finnomo.mw.enums.LockEventType;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.mw.repo.NotificationMessageLoggerRepository;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.DateUtility;
import com.finnomo.mw.utility.ValidatorUtility;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OrgResubmitKycTicketRequest implements TicketRequest {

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
	private NotificationMessageLoggerRepository notificationMessageRepo;

	@Autowired
	private Producer producer;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		Long customerId = getCustomerId(agentActionDto);
		CustomerKyc customerKyc = customerKycRepository
				.findFirstByCustomerIdAndIsEnabledOrderByCreationDateTimeDesc(customerId, Boolean.TRUE);
		ValidatorUtility.isNotNull(customerKyc, ResponseCodeConstants.NO_DATA_FOUND_CODE);
		log.info("Kyc validated");

		CustomerProfile customerProfile = customerProfileRepository.findByCustomerId(customerId);
		ValidatorUtility.isNotNull(customerProfile, ResponseCodeConstants.NO_DATA_FOUND_CODE);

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
			customerKyc.setKycStatus(KycStatus.SUCCESS);
			orgSubKYCs.forEach(s -> s.setSubKycStatus(KycStatus.SUCCESS));

			eventLockService.unlockByEvent(customerId, customerProfile.getMobile(), LockEventType.KYC_APPROVED);

			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.KYC_UPDATED_SUCCESSFULLY);
			queueDTO.setCodeConstant(EngagementConstants.ORG_KYC_APPROVED);
		} else if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {
			customerKyc.setKycStatus(KycStatus.FAILURE);
			orgSubKYCs.forEach(sub -> {
				if (agentActionDto.getFailedOrgSubTypes().contains(sub.getSubKycType())) {
					sub.setSubKycStatus(KycStatus.FAILURE);
				} else {
					sub.setSubKycStatus(KycStatus.SUCCESS);
					sub.setIsActive(Boolean.TRUE);
				}
			});

			eventLockService.lockByEvent(customerId, customerProfile.getMobile(), LockEventType.KYC_REJECTED);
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

		AgentDetail agentDetail = agentDetailRepository.findAdminAgent(customerId);
		if (agentDetail != null) {
			log.info("admin agent found for customerId: {}", customerId);
			queueDTO.setAgentId(agentDetail.getAgentDetailId());
		}
		webClient.saveCore(CoreConstants.SAVE_MERCHANT, masterData, MerchantCoreMasterData.class);
		NotificationMessageLogger message = notificationMessageRepo.findByCustomerIdAndTxnTypeAndStatusAndIsActive(
				String.valueOf(agentDetail.getAgentDetailId()), ClickAction.KYC_REJECTED.name(),
				ResponseCodeConstants.SUCCESS_STATUS, true);
		notificationMessageRepo.update(message, false);
		additionalFields.put(EngagementConstants.AGENT_NAME, agentDetail.getAgentName());
		producer.sendEmailAndSmsToTopic(queueDTO);
		return responseDTO;
	}

	@Override
	public String getAgentModule() {
		return "org_resubmit_kyc";
	}

}
