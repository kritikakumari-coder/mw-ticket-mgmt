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
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.OrganizationDetails;
import com.finnomo.mw.core.model.RolesAccessMapping;
import com.finnomo.mw.core.model.RolesAccessMapping.TicketStatus;
import com.finnomo.mw.core.repo.AgentDetailRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.core.repo.OrganizationDetailsRepository;
import com.finnomo.mw.core.repo.RolesAccessMappingRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.MerchantFunctionalityDTO;
import com.finnomo.mw.dto.OrgUpdateFunctionalityDto;
import com.finnomo.mw.dto.QueueDTO;
import com.finnomo.mw.dto.QueueDTO.NotificationChannels;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.NonNullBeanUtil;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UpdateOrgFunctionalityTicketRequest implements TicketRequest {

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Autowired
	private RolesAccessMappingRepository rolesAccessMappingRepository;

	@Autowired
	private CustomerProfileRepository customerProfileRepository;

	@Autowired
	OrganizationDetailsRepository organizationDetailsRepo;

	@Autowired
	private AgentDetailRepository agentDetailRepo;

	@Autowired
	private Producer producer;

	@Value("${brand.name}")
	private String brandName;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		log.info("taking action on upgrade merchant functionality ticket");
		Long customerId = getCustomerId(agentActionDto);
		ValidatorUtility.isNotNull(customerId, ResponseCodeConstants.INVALID_REQUEST_CODE);
		log.info("taking action for ticket: {}, customerId: {}", agentActionDto.getTicketId(), customerId);

		CustomerProfile customerProfile = customerProfileRepository.findByCustomerId(customerId);
		ValidatorUtility.isNotNull(customerProfile, ResponseCodeConstants.NO_DATA_FOUND_CODE);
		log.info("customer profile found for customerId: {}", customerId);

		log.info("checking ticket Data");
		String ticketData = agentActionDto.getTicket().getTicketData();
		ValidatorUtility.isNotNull(ticketData, ResponseCodeConstants.INVALID_REQUEST_CODE);

		OrgUpdateFunctionalityDto orgUpdateFunctionalityDto = Utility.getObjectFromTicketData(ticketData,
				OrgUpdateFunctionalityDto.class);
		ValidatorUtility.isNotNull(orgUpdateFunctionalityDto, ResponseCodeConstants.NO_DATA_FOUND_CODE);
		String adminAgentEmail = agentDetailRepo.findAdminAgent(customerId).getEmail() == null
				? customerProfile.getEmail()
				: agentDetailRepo.findAdminAgent(customerId).getEmail();
		log.info("Sending mail to admin agent email id:{}",adminAgentEmail);
		if (!ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			log.info("status is not success, so returning back");
			sendSuccessCommForUpdateFunctionality(111l, orgUpdateFunctionalityDto.getFunctionality(), customerProfile,
					"rejected", adminAgentEmail);
			return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
		}
		RolesAccessMapping rolesAccessMapping = rolesAccessMappingRepository
				.findByOrganizationCodeAndIsActive(customerId, true);

		if (rolesAccessMapping == null)
			rolesAccessMapping = RolesAccessMapping.builder().organizationCode(customerId).isActive(true)
					.isAllowed(true).isAppLoginEnabled(true).channel(Utility.getChannel(request))
					.userType(customerProfile.getUserType())
					.orgSubType(Utility.valueOf(customerProfile.getUserSubType())).build();

		NonNullBeanUtil.copyProperties(orgUpdateFunctionalityDto.getFunctionality(), rolesAccessMapping);
		rolesAccessMapping.setTicketStatus(TicketStatus.valueOf(agentActionDto.getApproveStatus().name()));

		if (orgUpdateFunctionalityDto.getFunctionality() != null
				&& orgUpdateFunctionalityDto.getFunctionality().getFundTransferApiCapabilities() != null) {
			log.info("Fund Transfer API Capabilities for Roles AccessMapping for org ID: {}",customerId);
			rolesAccessMapping.setFundTransferCapabilitiesAPI(orgUpdateFunctionalityDto
					.getFunctionality().getFundTransferApiCapabilities());
		}
		if (orgUpdateFunctionalityDto.getFunctionality() != null
				&& orgUpdateFunctionalityDto.getFunctionality().getFundTransferBoCapabilities() != null) {
			log.info("Fund Transfer BO Capabilities for Roles AccessMapping for org ID: {}",customerId);
			rolesAccessMapping.setFundTransferCapabilitiesAPI(orgUpdateFunctionalityDto
					.getFunctionality().getFundTransferBoCapabilities());
		}

		rolesAccessMappingRepository.save(rolesAccessMapping);
		if (orgUpdateFunctionalityDto.getFunctionality() != null
				&& orgUpdateFunctionalityDto.getFunctionality().getDigitalCapabilities() != null) {
			OrganizationDetails orgDetails = organizationDetailsRepo.findByOrgId(customerId);
			Map<String, Object> map = new HashMap<>();
			map.put("digitalCapabilities", orgUpdateFunctionalityDto.getFunctionality().getDigitalCapabilities());
			organizationDetailsRepo.update(String.valueOf(orgDetails.getId()), map);
		}
		if (orgUpdateFunctionalityDto.getFunctionality() != null
				&& orgUpdateFunctionalityDto.getFunctionality().getFundTransferApiCapabilities() != null) {
			OrganizationDetails orgDetails = organizationDetailsRepo.findByOrgId(customerId);
			Map<String, Object> map = new HashMap<>();
			map.put("fundTransferApiCapabilities",
					orgUpdateFunctionalityDto.getFunctionality().getFundTransferApiCapabilities());
			organizationDetailsRepo.update(String.valueOf(orgDetails.getId()), map);
		}
		if (orgUpdateFunctionalityDto.getFunctionality() != null
				&& orgUpdateFunctionalityDto.getFunctionality().getFundTransferBoCapabilities() != null) {
			OrganizationDetails orgDetails = organizationDetailsRepo.findByOrgId(customerId);
			Map<String, Object> map = new HashMap<>();
			map.put("fundTransferBoCapabilities",
					orgUpdateFunctionalityDto.getFunctionality().getFundTransferBoCapabilities());
			organizationDetailsRepo.update(String.valueOf(orgDetails.getId()), map);
		}
		sendSuccessCommForUpdateFunctionality(111l, orgUpdateFunctionalityDto.getFunctionality(), customerProfile,
				"approved", adminAgentEmail);
		return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
	}

	private void sendSuccessCommForUpdateFunctionality(Long requestId, MerchantFunctionalityDTO currentConfig,
			CustomerProfile customerProfile, String ticketAction, String email) {

		try {
			log.info(ApplicationConstants.LOG_PREFIX + "sendSuccessCommForUpdateFunctionality started", requestId);

			Map<String, Object> payerMap = new HashMap<>();
			payerMap.put(EngagementConstants.ORGANIZATION_NAME, customerProfile.getFirstName());
			payerMap.put(EngagementConstants.MOBILE, customerProfile.getMobile());
			payerMap.put(EngagementConstants.BRAND_NAME, brandName);
			payerMap.put(EngagementConstants.CASH_IN,
					getFunctionalityStatus(String.valueOf(currentConfig.getCashIn())));
			payerMap.put(EngagementConstants.CASH_OUT,
					getFunctionalityStatus(String.valueOf(currentConfig.getCashOut())));
			payerMap.put(EngagementConstants.ORG_REG,
					getFunctionalityStatus(String.valueOf(currentConfig.getOrganizationRegistration())));
			payerMap.put(EngagementConstants.CUST_REG,
					getFunctionalityStatus(String.valueOf(currentConfig.getCustomerRegistration())));
			payerMap.put(EngagementConstants.ACTION, ticketAction);
			QueueDTO notification = QueueDTO.builder().email(email)
					.lang(customerProfile.getAppLanguage() != null ? customerProfile.getAppLanguage() : "en")
					.notificationChannel(NotificationChannels.EMAIL).additionalFields(payerMap)
					.codeConstant(EngagementConstants.ORG_ACCESS_FUNCTIONALITY_STATUS_UPDATE).build();
			producer.sendEmailAndSmsToTopic(notification);
			notification.setNotificationChannel(NotificationChannels.MESSAGE);
			log.info("Notification queued in kafka");
		} catch (Exception e) {
			log.error("Error while putting notification in kafka : {}", e.getMessage());
		}
	}

	private String getFunctionalityStatus(String status) {
		return status.equals("true") ? "enable" : "disable";

	}

	@Override
	public String getAgentModule() {
		return "org_update_profile";
	}

}
