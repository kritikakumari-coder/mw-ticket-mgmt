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
import com.finnomo.mw.dto.QueueDTO;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.enums.ClickAction;
import com.finnomo.mw.enums.LockEventType;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.service.NotificationService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.DateUtility;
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
	private NotificationService notificationService;
	@Value("${brand.name}")
	private String brandName;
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

		Map<String, Object> kycUpdates = new HashMap<>();
		ResponseDTO responseDTO = null;
		
		Map<String, Object> additionalFields = new HashMap<>();
		additionalFields.put(EngagementConstants.DATE_TIME, DateUtility.notificationDateTime());
		
		QueueDTO queueDTO = QueueDTO.builder().customerId(customerId).lang(customerProfile.getAppLanguage()).build();
		if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			log.info("approvedStatus is Success");
			kycUpdates.put(CustomerKycRepository.KYC_STATUS, KycStatus.SUCCESS);
			kycUpdates.put(CustomerKycRepository.IS_ENABLED, Boolean.TRUE);

			eventLockService.unlockByEvent(customerId, customerProfile.getMobile(), LockEventType.KYC_APPROVED);
			eventLockService.unlockByEvent(customerId, customerProfile.getMobile(), LockEventType.QID_EXTENDED);
			
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.KYC_UPDATED_SUCCESSFULLY);
			queueDTO.setCodeConstant(EngagementConstants.CUSTOMER_KYC_APPROVED);
		} else if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {

			log.info("approvedStatus is Failure");
			kycUpdates.put(CustomerKycRepository.KYC_STATUS, KycStatus.FAILURE);
			eventLockService.lockByEvent(customerId, customerProfile.getMobile(), LockEventType.KYC_REJECTED);
			Map<String, Object> map = new HashMap<>();
			map.put(ApplicationConstants.REJECTION_REASON, agentActionDto.getApproveReason());
			map.put(EngagementConstants.BRAND_NAME, brandName);
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.KYC_REJECTED_SUCCESSFULLY);

			notificationService.sendInAppNotification(customerId, ClickAction.KYC_REJECTED.name(), map,
					ClickAction.KYC_REJECTED.name());
			queueDTO.setCodeConstant(EngagementConstants.CUSTOMER_KYC_REJECT);
			additionalFields.put(EngagementConstants.REJECTION_REASON, agentActionDto.getApproveReason());
		} else {
			log.info("approvedStatus is neither Success not Failure");
			throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}
		
		queueDTO.setAdditionalFields(additionalFields);
		producer.sendEmailAndSmsToTopic(queueDTO);

		customerKycRepository.updateCustomerKyc(customerKyc, kycUpdates);

		return responseDTO;
	}

	@Override
	public String getAgentModule() {
		return "registration";
	}

}
