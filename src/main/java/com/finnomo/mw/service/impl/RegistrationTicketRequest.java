package com.finnomo.mw.service.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.MDC;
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
import com.finnomo.mw.dto.KycLimitMaster;
import com.finnomo.mw.dto.OcrJourney;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.enums.ClickAction;
import com.finnomo.mw.enums.LockEventType;
import com.finnomo.mw.enums.OcrAction;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.model.LockingGrid;
import com.finnomo.mw.mw.repo.KycLimitMasterRepository;
import com.finnomo.mw.service.NotificationService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.ValidatorUtility;
import com.finnomo.mw.utility.WebClientUtility;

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
	@Value("${wait.time}")
	protected String waitTime;
	@Autowired
	private KycLimitMasterRepository kycLimitMasterRepository;
	@Autowired
	private WebClientUtility webClientUtility;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		Long customerId = getCustomerId(agentActionDto);
		//mo engage
		Map<String, String> dataMap = new HashMap<>();
		dataMap.put("type", "REGISTRATION");
		CustomerKyc customerKyc = customerKycRepository
				.findFirstByCustomerIdAndIsEnabledOrderByCreationDateTimeDesc(customerId, Boolean.TRUE);
		ValidatorUtility.isNotNull(customerKyc, ResponseCodeConstants.NO_DATA_FOUND_CODE);
		log.info("Kyc validated");

		CustomerProfile customerProfile = customerProfileRepository.findByCustomerId(customerId);
		ValidatorUtility.isNotNull(customerProfile, ResponseCodeConstants.NO_DATA_FOUND_CODE);

		Map<String, Object> kycUpdates = new HashMap<>();
		ResponseDTO responseDTO = null;

		Map<String, Object> map = new HashMap<>();
		map.put(EngagementConstants.WAIT_TIME, waitTime);
		String ecrStatus=null;

		if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			log.info("approvedStatus is Success");
			ecrStatus="ACTIVE";
			dataMap.put("status", LockingGrid.ProfileLock.ACTIVE.name());
			dataMap.put("review_outcome", ApprovalStatus.APPROVED.name());
			kycUpdates.put(CustomerKycRepository.KYC_STATUS, KycStatus.SUCCESS);
			kycUpdates.put(CustomerKycRepository.IS_ENABLED, Boolean.TRUE);
			eventLockService.unlockByEvent(request, customerId, customerProfile.getMobile(), LockEventType.KYC_APPROVED, customerKyc.getKycStatus(), KycStatus.SUCCESS);
			eventLockService.unlockByEvent(request, customerId, customerProfile.getMobile(), LockEventType.QID_EXTENDED, customerKyc.getKycStatus(), KycStatus.SUCCESS);
			String balanceLimit = Optional
					.ofNullable(kycLimitMasterRepository.findByUserTypeAndUserSubTypeAndKycType(
							customerProfile.getUserType(), customerProfile.getUserSubType(), customerKyc.getKycType()))
					.map(KycLimitMaster::getMaxWalletBalanceLimit).map(Object::toString).orElse("0");

			Map<String, String> additionalFields = new HashMap<>();
			additionalFields.put(EngagementConstants.KYC_TYPE, customerKyc.getKycType().name());
			additionalFields.put(EngagementConstants.WALLET_LIMIT, balanceLimit);
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.KYC_UPDATED_SUCCESSFULLY);
			//pdd59
			webClientUtility.allocateIban(customerProfile,MDC.get(ApplicationConstants.CORRELATION_ID_FOR_LOGGING));
			notificationService.sendEmailAndSmsToCustomer(customerId, EngagementConstants.CUSTOMER_KYC_APPROVED, map);
		} else if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {
			log.info("approvedStatus is Failure");
			ecrStatus="KYC_REJECTED";
			dataMap.put("status", LockingGrid.ProfileLock.INACTIVE_KYCREJECT.name());
			dataMap.put("review_outcome", ApprovalStatus.REJECTED.name());
			dataMap.put("failure_reason", agentActionDto.getApproveReason());
			dataMap.put("reject_stage","Manual_review" );
			dataMap.put("rejection_reason", agentActionDto.getApproveReason());
			log.info("starting to push transition event for Registration_Rejected");
			notificationService.pushTransitionEvent(ApplicationConstants.Registration_Rejected, customerProfile, null, customerId, dataMap);
			log.info("transition event pushed successfully for Registration_Rejected");
			//CR438
			log.info("checking for approvereason");
			if(agentActionDto.getApproveReason()!=null &&  (ApplicationConstants.DOCUMENT_REJECTED.equalsIgnoreCase(agentActionDto.getApproveReason()) || ApplicationConstants.SELFIE_EYEGAZE_REJECTED.equalsIgnoreCase(agentActionDto.getApproveReason())))
			{
				log.info("create an entry in ocr journey with reject reason : {}",agentActionDto.getApproveReason());
				OcrJourney ocrJourney =OcrJourney.builder()
						.mobile(customerProfile.getMobile())
						.action(OcrAction.RESUBMIT_KYC)
						.kycRejectionReason(agentActionDto.getApproveReason())
						.build();
				webClientUtility.createOcrJourneyForKyc(ocrJourney);

			}
			kycUpdates.put(CustomerKycRepository.KYC_STATUS, KycStatus.FAILURE);
			eventLockService.lockByEvent(request, customerId, customerProfile.getMobile(), LockEventType.KYC_REJECTED, customerKyc.getKycStatus(), KycStatus.FAILURE);
			map.put(ApplicationConstants.REJECTION_REASON, agentActionDto.getApproveReason());
			map.put(EngagementConstants.BRAND_NAME, brandName);
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.KYC_REJECTED_SUCCESSFULLY);

			notificationService.sendInAppNotification(customerId, ClickAction.KYC_REJECTED.name(), map,
					ClickAction.KYC_REJECTED.name());
			notificationService.sendEmailAndSmsToCustomer(customerId, EngagementConstants.CUSTOMER_KYC_REJECT, map);
		} else {
			log.info("approvedStatus is neither Success not Failure");
			throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}

		CustomerKyc updatedCustomerKyc = customerKycRepository.updateCustomerKyc(customerKyc, kycUpdates);
		// userdetails to be send to moengage
		if(Boolean.TRUE.equals(KycStatus.SUCCESS.equals(updatedCustomerKyc.getKycStatus()))){
			log.info("starting to push transition event for User_Details for customerId : {}", customerId);
			dataMap.put("kyc_completion_date", updatedCustomerKyc.getUpdateTimestamp().toString());
			notificationService.pushTransitionEvent(ApplicationConstants.User_Details, customerProfile, null, customerId, dataMap);
			log.info("transition event pushed successfully for User_Details");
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

	@Override
	public String getAgentModule() {
		return "registration";
	}

}
