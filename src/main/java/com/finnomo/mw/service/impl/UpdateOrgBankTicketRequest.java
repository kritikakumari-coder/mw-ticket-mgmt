package com.finnomo.mw.service.impl;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.EngagementConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.OrganizationBeneficiaryBank;
import com.finnomo.mw.core.model.OrganizationDetails;
import com.finnomo.mw.core.repo.AgentDetailRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.core.repo.OrganizationBankRepository;
import com.finnomo.mw.core.repo.OrganizationDetailsRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.OrgUpdateBankDto;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.service.NotificationService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.NonNullBeanUtil;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

/**
 * @author sagar.kalra
 */

@Service
@Slf4j
public class UpdateOrgBankTicketRequest implements TicketRequest {

	@Autowired
	private OrganizationBankRepository organizationBankRepository;

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Autowired
	private ImageService imageService;

	@Autowired
	private NotificationService notificationService;

	@Autowired
	private CustomerProfileRepository customerProfileRepository;

	@Autowired
	private AgentDetailRepository agentDetailRepository;
	
	@Autowired
	private OrganizationDetailsRepository orgDetailsRepository;

	@Value("${call.center.help.details}")
	private String customerCareHelp;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		Long customerId = getCustomerId(agentActionDto);
		CustomerProfile custProfile = customerProfileRepository.findByCustomerId(customerId);
		OrganizationDetails orgDetail = orgDetailsRepository.findByOrgId(customerId);

		AgentDetail adminAgent = agentDetailRepository.getAgentDetail(orgDetail);		
		Map<String, Object> map = new HashMap<>();
		map.put(EngagementConstants.FIRST_NAME, custProfile.getFirstName());
		map.put(EngagementConstants.TICKET_ID, agentActionDto.getTicketId());
		map.put(EngagementConstants.CC_DETAILS, customerCareHelp);
		if (!ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			log.info("status is not success, so returning back");
			notificationService.sendEmailAndSmsToCustomer(customerId, EngagementConstants.UPDATE_BANK_REJECTED, map);
			if (adminAgent != null)
				notificationService.sendEmailAndSmsToAgent(adminAgent.getAgentDetailId(),
						EngagementConstants.UPDATE_BANK_REJECTED, map);
			return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
		}
		log.info("approves status is success");

		ValidatorUtility.isNotNull(customerId, ResponseCodeConstants.INVALID_REQUEST_CODE);
		log.info("taking action for ticket: {}, customerId: {}", agentActionDto.getTicketId(), customerId);

		log.info("checking ticket Data");
		String ticketData = agentActionDto.getTicket().getTicketData();
		ValidatorUtility.isNotNull(ticketData, ResponseCodeConstants.INVALID_REQUEST_CODE);

		OrgUpdateBankDto orgUpdateBankDto = Utility.getObjectFromTicketData(ticketData, OrgUpdateBankDto.class);

		if (CollectionUtils.isNotEmpty(orgUpdateBankDto.getImageIds())) {
			log.info("mapping imageIds");
			imageService.saveCustomerImages(customerId, orgUpdateBankDto.getImageIds());
		}

		OrganizationBeneficiaryBank orgBank = organizationBankRepository
				.findFirstByOrganisationCodeAndIsActiveAndOrganisationSubAccountType(customerId, true,
						orgUpdateBankDto.getUpdateBank().getOrganizationSubAccountType());
		ValidatorUtility.isNotNull(orgBank, ResponseCodeConstants.NO_DATA_FOUND_CODE);
		log.info("org Bank found for customerId: {}", customerId);

		NonNullBeanUtil.copyProperties(orgUpdateBankDto.getUpdateBank(), orgBank);
		organizationBankRepository.save(orgBank);
		notificationService.sendEmailAndSmsToCustomer(customerId, EngagementConstants.UPDATE_BANK_SUCCESS, map);
		if (adminAgent != null)
			notificationService.sendEmailAndSmsToAgent(adminAgent.getAgentDetailId(),
					EngagementConstants.UPDATE_BANK_SUCCESS, map);
		return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
	}

	@Override
	public String getAgentModule() {
		return "org_update_profile";
	}

}
