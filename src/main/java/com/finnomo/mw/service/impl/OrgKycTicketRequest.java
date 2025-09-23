package com.finnomo.mw.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.MDC;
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
import com.finnomo.mw.core.model.CustomerProfile.UserSubType;
import com.finnomo.mw.core.model.OrgSubKYC;
import com.finnomo.mw.core.model.OrganizationDetails;
import com.finnomo.mw.core.repo.AgentDetailRepository;
import com.finnomo.mw.core.repo.CustomerKycRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.core.repo.OrgSubKycRepository;
import com.finnomo.mw.core.repo.OrganizationDetailsRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.ManualWpsSubmitReqDTO;
import com.finnomo.mw.dto.MerchantCoreMasterData;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.enums.ClickAction;
import com.finnomo.mw.enums.LockEventType;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.service.NotificationService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.DateUtility;
import com.finnomo.mw.utility.ValidatorUtility;
import com.finnomo.mw.utility.WebClientUtility;
import com.finnomo.mw.utility.WpsUtility;

import lombok.extern.slf4j.Slf4j;

/**
 * @author sagar.kalra
 */

@Slf4j
@Service
public class OrgKycTicketRequest implements TicketRequest {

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
	private NotificationService notificationService;
	@Autowired
	private AgentDetailRepository agentDetailRepository;

	@Autowired
	private CustomerProfileRepository customerProfileRepository;
	
	@Autowired
	private OrganizationDetailsRepository orgDetailsRepository;
	
	@Autowired
	private WebClientUtility webClientUtility;
	
	@Autowired
	private WpsUtility wpsUtility;

	@Value("${brand.name}")
	private String brandName;
	@Value("${call.center.help.details}")
	private String customerCareHelp;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		Long customerId = getCustomerId(agentActionDto);
		CustomerKyc customerKyc = customerKycRepository
				.findFirstByCustomerIdAndIsEnabledOrderByCreationDateTimeDesc(customerId, Boolean.TRUE);
		ValidatorUtility.isNotNull(customerKyc, ResponseCodeConstants.NO_DATA_FOUND_CODE);
		log.info("Kyc validated");

		CustomerProfile customerProfile = customerProfileRepository.findByCustomerId(customerId);
		ValidatorUtility.isNotNull(customerProfile, ResponseCodeConstants.NO_DATA_FOUND_CODE);
		//mo engage
		Map<String, String> dataMap = new HashMap<>();
		dataMap.put("type", "REGISTRATION");

		if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())
				&& CollectionUtils.isEmpty(agentActionDto.getFailedOrgSubTypes())) {
			log.info("not mentioned the failed orgSubTypes for ticketId: {}, since rejected",
					agentActionDto.getTicketId());
			throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}

		List<OrgSubKYC> orgSubKYCs = orgSubKycRepository.findAllByCustomerKycId(customerKyc.getKycDetailsId());
		ValidatorUtility.isNotNull(orgSubKYCs, ResponseCodeConstants.INVALID_REQUEST_CODE);
		OrganizationDetails orgDetail = null;
		if(customerProfile.getEmail() == null) {
			orgDetail = orgDetailsRepository.findByOrgId(customerId);
		}
		
		Map<String, Object> map = new HashMap<>();
		map.put(EngagementConstants.DATE_TIME, DateUtility.notificationDateTime());
		map.put(EngagementConstants.MOBILE, customerProfile.getMobile());
		map.put(EngagementConstants.EMAIL, customerProfile.getEmail() != null ? customerProfile.getEmail() : orgDetail.getNotificationEmail());
		customerKyc.setKycTicketId(String.valueOf(agentActionDto.getTicketId()));
		ResponseDTO responseDTO = null;
		AgentDetail agentDetail = agentDetailRepository.findAdminAgent(customerId);

		if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			dataMap.put("review_outcome", ApprovalStatus.APPROVED.name());
			customerKyc.setKycStatus(KycStatus.SUCCESS);
			orgSubKYCs.forEach(s -> s.setSubKycStatus(KycStatus.SUCCESS));

			//wps
			if(Boolean.TRUE.equals(customerProfile.getIsWpsEnabled())) {
				log.info("calling manualWpsSubmit(Registration service) for kyc approved ticket. CustomerProfile : {})",customerProfile);
				ManualWpsSubmitReqDTO manualWpsSubmitReqDTO = ManualWpsSubmitReqDTO.builder().orgId(customerProfile.getCustomerId()).build();
				wpsUtility.manualWpsSubmit(request, manualWpsSubmitReqDTO);
			}

			eventLockService.unlockByEvent(request, customerId, customerProfile.getMobile(), LockEventType.KYC_APPROVED, null, customerKyc.getKycStatus());

			notificationService.sendEmailAndSmsToCustomer(customerId, EngagementConstants.UPDATE_ORG_KYC_SUCCESS_CODE,
					map);
			notificationService.sendEmailAndSmsToAgent(agentDetail.getAgentDetailId(),
					EngagementConstants.UPDATE_ORG_KYC_SUCCESS_CODE, map);
			//pdd59
			webClientUtility.allocateIban(customerProfile,MDC.get(ApplicationConstants.CORRELATION_ID_FOR_LOGGING));
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.KYC_UPDATED_SUCCESSFULLY);
		} else if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {
			dataMap.put("review_outcome", ApprovalStatus.REJECTED.name());
			dataMap.put("failure_reason", agentActionDto.getApproveReason());
			dataMap.put("reject_stage","Manual_review" );
			dataMap.put("rejection_reason", agentActionDto.getApproveReason());
			log.info("starting to push transition event for Registration_Rejected");
			notificationService.pushTransitionEvent(ApplicationConstants.Registration_Rejected, customerProfile, null, customerId, dataMap);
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

			eventLockService.lockByEvent(request, customerId, customerProfile.getMobile(), LockEventType.KYC_REJECTED, null, customerKyc.getKycStatus());

			map.put(ApplicationConstants.REJECTION_REASON, agentActionDto.getApproveReason());
			map.put(EngagementConstants.BRAND_NAME, brandName);
			map.put(EngagementConstants.CC_DETAILS, customerCareHelp);
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.KYC_REJECTED_SUCCESSFULLY);

			notificationService.sendInAppNotificationToAgent(agentDetail.getAgentDetailId(), ClickAction.KYC_REJECTED.name(),
					map, ClickAction.KYC_REJECTED.name());
			if (customerProfile.getUserSubType().equals(UserSubType.SMALL_SHOP_MERCHANT)) {
				notificationService.sendEmailAndSmsToCustomer(customerId,
						EngagementConstants.SMALL_SHOP_MERCHANT_KYC_FAILURE_CODE, map);
				notificationService.sendEmailAndSmsToAgent(agentDetail.getAgentDetailId(),
						EngagementConstants.SMALL_SHOP_MERCHANT_KYC_FAILURE_CODE, map);
			} else {
				notificationService.sendEmailAndSmsToCustomer(customerId,
						EngagementConstants.UPDATE_ORG_KYC_FAILURE_CODE, map);
				notificationService.sendEmailAndSmsToAgent(agentDetail.getAgentDetailId(),
						EngagementConstants.UPDATE_ORG_KYC_FAILURE_CODE, map);
			}
		} else {
			log.info("approvedStatus is neither Success not Failure");
			throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}

		MerchantCoreMasterData masterData = MerchantCoreMasterData.builder().customerKyc(customerKyc)
				.orgSubKycList(orgSubKYCs).build();

		webClient.saveCore(CoreConstants.SAVE_MERCHANT, masterData, MerchantCoreMasterData.class);

		//mo engage
		log.info("starting to push transition event for Manual_Kyc_Review");
		notificationService.pushTransitionEvent(ApplicationConstants.Slab_Kyc_Review, customerProfile, null, customerId, dataMap);
		log.info("transition event pushed successfully for Manual_Kyc_Review");
		return responseDTO;
	}

	@Override
	public String getAgentModule() {
		return "org_resubmit_kyc";
	}

}
