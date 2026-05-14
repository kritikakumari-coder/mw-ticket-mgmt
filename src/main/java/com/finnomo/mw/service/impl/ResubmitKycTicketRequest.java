package com.finnomo.mw.service.impl;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.EngagementConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.CustomerKyc;
import com.finnomo.mw.core.model.CustomerKyc.KycStatus;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.CustomerProfile.UserType;
import com.finnomo.mw.core.repo.CustomerKycRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.OcrJourney;
import com.finnomo.mw.dto.QueueDTO;
import com.finnomo.mw.dto.QueueDTO.NotificationChannels;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.enums.LockEventType;
import com.finnomo.mw.enums.OcrAction;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.model.LockingGrid;
import com.finnomo.mw.service.NotificationService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.ValidatorUtility;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ResubmitKycTicketRequest implements TicketRequest {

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
		dataMap.put("type", "RESUBMIT");
		String ecrStatus = null;
		if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			log.info("approvedStatus is Success");
			ecrStatus = "ACTIVE";
			dataMap.put("status", LockingGrid.ProfileLock.ACTIVE.name());
			dataMap.put("review_outcome", ApprovalStatus.APPROVED.name());
			kycUpdates.put(CustomerKycRepository.KYC_STATUS, KycStatus.SUCCESS);
			kycUpdates.put(CustomerKycRepository.IS_ENABLED, Boolean.TRUE);

			eventLockService.unlockByEvent(request, customerId, customerProfile.getMobile(), LockEventType.KYC_APPROVED,
					customerKyc.getKycStatus(), KycStatus.SUCCESS);
			eventLockService.unlockByEvent(request, customerId, customerProfile.getMobile(), LockEventType.QID_EXTENDED,
					customerKyc.getKycStatus(), KycStatus.SUCCESS);
			// pdd59
			webClientUtility.allocateIban(customerProfile, MDC.get(ApplicationConstants.CORRELATION_ID_FOR_LOGGING));

			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.KYC_UPDATED_SUCCESSFULLY);

		} else if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {

			log.info("approvedStatus is Failure");
			ecrStatus = "KYC_REJECTED";
			dataMap.put("status", LockingGrid.ProfileLock.INACTIVE_KYCREJECT.name());
			dataMap.put("review_outcome", ApprovalStatus.REJECTED.name());
			dataMap.put("failure_reason", agentActionDto.getApproveReason());
			dataMap.put("reject_stage", "Manual_review");
			dataMap.put("rejection_reason", agentActionDto.getApproveReason());
			log.info("starting to push transition event for Registration_Rejected");
			notificationService.pushTransitionEvent(ApplicationConstants.Registration_Rejected, customerProfile, null,
					customerId, dataMap);
			log.info("transition event pushed successfully for Registration_Rejected");
			// CR438
			log.info("checking for approvereason");
			if (agentActionDto.getApproveReason() != null
					&& (ApplicationConstants.DOCUMENT_REJECTED.equalsIgnoreCase(agentActionDto.getApproveReason())
							|| ApplicationConstants.SELFIE_EYEGAZE_REJECTED
									.equalsIgnoreCase(agentActionDto.getApproveReason()))) {
				log.info("create an entry in ocr journey with reject reason : {}", agentActionDto.getApproveReason());
				OcrJourney ocrJourney = OcrJourney.builder()
						.mobile(customerProfile.getMobile())
						.action(OcrAction.RESUBMIT_KYC)
						.kycRejectionReason(agentActionDto.getApproveReason())
						.build();
				webClientUtility.createOcrJourneyForKyc(ocrJourney);

			}
			kycUpdates.put(CustomerKycRepository.KYC_STATUS, KycStatus.FAILURE);
			eventLockService.lockByEvent(request, customerId, customerProfile.getMobile(), LockEventType.KYC_REJECTED,
					customerKyc.getKycStatus(), KycStatus.FAILURE);

			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.KYC_REJECTED_SUCCESSFULLY);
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
		if (ecrStatus != null) {
			webClientUtility.notifyCustomerStatus(customerProfile.getCustomerId(), ecrStatus);
		}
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
		return "re_submit_kyc";
	}

}
