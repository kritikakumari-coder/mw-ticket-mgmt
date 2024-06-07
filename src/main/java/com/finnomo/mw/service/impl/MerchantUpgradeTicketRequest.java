package com.finnomo.mw.service.impl;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.constants.EngagementConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.OrganizationDetails;
import com.finnomo.mw.core.repo.AgentDetailRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.core.repo.OrganizationDetailsRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.MerchantUpgradeDto;
import com.finnomo.mw.dto.QueueDTO;
import com.finnomo.mw.dto.QueueDTO.NotificationChannels;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.enums.ClickAction;
import com.finnomo.mw.enums.NotificationType;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;

/**
 * @author sagar.kalra
 */
@Service
@Slf4j
public class MerchantUpgradeTicketRequest implements TicketRequest {

	@Autowired
	private CustomerProfileRepository customerProfileRepository;

	@Autowired
	private WebClientUtility webClient;

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Autowired
	private Producer producer;

	@Value("${brand.name}")
	private String brandName;

	@Value("${call.center.help.details}")
	private String customerCareHelp;

	@Autowired
	private AgentDetailRepository agentDetailRepository;
	
	@Autowired
	private OrganizationDetailsRepository organizationDetailsRepo;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		Long customerId = getCustomerId(agentActionDto);
		ValidatorUtility.isNotNull(customerId, ResponseCodeConstants.INVALID_REQUEST_CODE);

		CustomerProfile customerProfile = customerProfileRepository.findByCustomerId(customerId);
		ValidatorUtility.isNotNull(customerProfile, ResponseCodeConstants.PROFILE_DOES_NOT_EXISTS);
		log.info("profile exists for customerId: {}", customerId);

		Map<String, Object> map = new HashMap<>();
		map.put(EngagementConstants.FIRST_NAME, customerProfile.getFirstName());
		map.put(EngagementConstants.MOBILE, customerProfile.getMobile());
		map.put(EngagementConstants.BRAND_NAME, brandName);
		map.put(EngagementConstants.MODULE, "Upgrade Merchant");
		map.put(EngagementConstants.CUSTOMER_CARE_HELP, customerCareHelp);
		QueueDTO queueDTO = QueueDTO.builder().codeConstant(EngagementConstants.UPGRADE_MERCHANT)
				.lang(customerProfile.getAppLanguage()).additionalFields(map).build();
		ResponseDTO responseDTO = null;

		if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {
			queueDTO.setCodeConstant(EngagementConstants.UPGRADE_MERCHANT_FAILURE);
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
			log.info("request rejected successfully for ticketId: {}", agentActionDto.getTicketId());

		} else if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {

			log.info("request is success for updating ");
			String ticketData = agentActionDto.getTicket().getTicketData();
			ValidatorUtility.isNotNull(ticketData, ResponseCodeConstants.INVALID_REQUEST_CODE);
			MerchantUpgradeDto merchantUpgradeDto = Utility.getObjectFromTicketData(ticketData,
					MerchantUpgradeDto.class);
			merchantUpgradeDto.setCustomerId(customerId);

			log.info("saving details after changing subType");
			webClient.saveCore(CoreConstants.MERCHANT_UPGRADE, merchantUpgradeDto);
			log.info("saved details after changing subType");

			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
		} else {
			log.info("approvedStatus is neither Success not Failure");
			throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}
		OrganizationDetails orgDetail = organizationDetailsRepo.findByOrgId(customerId);
		AgentDetail agentDetail = agentDetailRepository.getAgentDetail(orgDetail);
		if (agentDetail != null) {
			log.info("admin agent found for customerId: {}", customerId);
			queueDTO.setAgentId(agentDetail.getAgentDetailId());
		}

		producer.sendEmailAndSmsToTopic(queueDTO);
		sendInAppNotification(queueDTO, agentActionDto);

		return responseDTO;
	}

	@Override
	public String getAgentModule() {
		return "view_approve_merchant_functionality";
	}

	private void sendInAppNotification(QueueDTO queueDTO, AgentActionDto agentActionDto) {
		String actionType = null;
		if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus()))
			actionType = ClickAction.UPGRADE_MERCHANT_FAILURE.name();
		else if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus()))
			actionType = ClickAction.UPGRADE_MERCHANT.name();
		
		queueDTO.setActionType(actionType);
		queueDTO.setNotificationType(NotificationType.INAPP.name());
		queueDTO.setNotificationChannel(NotificationChannels.INAPP);
		producer.sendMsgToTopic(queueDTO);
	}

}
