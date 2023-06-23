package com.finnomo.mw.service.impl;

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
import com.finnomo.mw.core.repo.CustomerKycRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.QueueDTO;
import com.finnomo.mw.dto.QueueDTO.NotificationChannels;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.enums.ClickAction;
import com.finnomo.mw.enums.LockEventType;
import com.finnomo.mw.enums.NotificationType;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class RegistrationTicketRequest implements TicketRequest {

	@Autowired
	private CustomerKycRepository customerKycRepository;
	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;
	@Autowired
	private EventLockService eventLockService;
	@Autowired
	private CustomerProfileRepository customerProfileRepository;
	@Autowired
	private Producer producer;
	@Value("${brand.name}")
	private String brandName;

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

		if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			log.info("approvedStatus is Success");
			kycUpdates.put(CustomerKycRepository.KYC_STATUS, KycStatus.SUCCESS);
			kycUpdates.put(CustomerKycRepository.IS_ENABLED, Boolean.TRUE);

			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.KYC_UPDATED_SUCCESSFULLY);

		} else if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {

			log.info("approvedStatus is Failure");
			kycUpdates.put(CustomerKycRepository.KYC_STATUS, KycStatus.FAILURE);
			eventLockService.lockByEvent(customerId, customerProfile.getMobile(), LockEventType.KYC_REJECTED);
			Map<String, Object> map = new HashMap<>();
			map.put(ApplicationConstants.REJECTION_REASON, agentActionDto.getApproveReason());
			map.put(EngagementConstants.BRAND_NAME, brandName);
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.KYC_REJECTED_SUCCESSFULLY);
			QueueDTO queueDTO = QueueDTO.builder().customerId(customerId).lang(customerProfile.getAppLanguage())
					.notificationChannel(NotificationChannels.INAPP).actionType(ClickAction.KYC_REJECTED.name())
					.notificationType(NotificationType.INAPP.toString()).additionalFields(map).build();
			producer.sendMsgToTopic(queueDTO);
		} else {
			log.info("approvedStatus is neither Success not Failure");
			throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}

		customerKycRepository.updateCustomerKyc(customerKyc, kycUpdates);

		return responseDTO;
	}

	@Override
	public String getAgentModule() {
		return "registration";
	}

}
