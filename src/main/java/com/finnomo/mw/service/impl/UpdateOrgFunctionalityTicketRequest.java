package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.RolesAccessMapping;
import com.finnomo.mw.core.model.RolesAccessMapping.TicketStatus;
import com.finnomo.mw.core.repo.RolesAccessMappingRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.OrgUpdateFunctionalityDto;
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
		ValidatorUtility.isNotNull(agentActionDto.getTicket().getTicketData(), ResponseCodeConstants.EXCEPTION_CODE);

		OrgUpdateFunctionalityDto orgUpdateFunctionalityDto = Utility
				.getObjectFromTicketData(agentActionDto.getTicket().getTicketData(), OrgUpdateFunctionalityDto.class);

		RolesAccessMapping rolesAccessMapping = rolesAccessMappingRepository
				.findByOrganizationCodeAndTicketStatus(customerId, TicketStatus.PENDING);
		ValidatorUtility.isNotNull(rolesAccessMapping, ResponseCodeConstants.NO_DATA_FOUND_CODE);
		log.info("rolesAccessMapping found for customerId: {}", customerId);

		NonNullBeanUtil.copyProperties(orgUpdateFunctionalityDto.getFunctionality(), rolesAccessMapping);
		rolesAccessMappingRepository.save(rolesAccessMapping);

		return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
	}

	@Override
	public String getAgentModule() {
		return "org_update_profile";
	}

}
