package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.OrganizationBeneficiaryBank;
import com.finnomo.mw.core.repo.OrganizationBankRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.OrgUpdateBankDto;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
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

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {

		if (!ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			log.info("status is not success, so returning back");
			return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
		}
		log.info("approves status is success");
		Long customerId = getCustomerId(agentActionDto);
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

		return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
	}

	@Override
	public String getAgentModule() {
		return "org_update_profile";
	}

}
