package com.finnomo.mw.service.impl;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.RolesAccessMapping;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.core.repo.OrganizationDetailsRepository;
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

	@Autowired
	private CustomerProfileRepository customerProfileRepository;

	@Autowired
	OrganizationDetailsRepository organizationDetailsRepo;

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

		CustomerProfile customerProfile = customerProfileRepository.findByCustomerId(customerId);
		ValidatorUtility.isNotNull(customerProfile, ResponseCodeConstants.NO_DATA_FOUND_CODE);
		log.info("customer profile found for customerId: {}", customerId);

		log.info("checking ticket Data");
		String ticketData = agentActionDto.getTicket().getTicketData();
		ValidatorUtility.isNotNull(ticketData, ResponseCodeConstants.INVALID_REQUEST_CODE);

		OrgUpdateFunctionalityDto orgUpdateFunctionalityDto = Utility.getObjectFromTicketData(ticketData,
				OrgUpdateFunctionalityDto.class);
		ValidatorUtility.isNotNull(orgUpdateFunctionalityDto, ResponseCodeConstants.NO_DATA_FOUND_CODE);

		RolesAccessMapping rolesAccessMapping = rolesAccessMappingRepository
				.findByOrganizationCodeAndIsActive(customerId, true);

		if (rolesAccessMapping == null)
			rolesAccessMapping = RolesAccessMapping.builder().organizationCode(customerId).isActive(true)
					.isAllowed(true).isAppLoginEnabled(true).channel(Utility.getChannel(request))
					.userType(customerProfile.getUserType())
					.orgSubType(Utility.valueOf(customerProfile.getUserSubType())).build();

		NonNullBeanUtil.copyProperties(orgUpdateFunctionalityDto.getFunctionality(), rolesAccessMapping);
		rolesAccessMappingRepository.save(rolesAccessMapping);
		if (orgUpdateFunctionalityDto.getFunctionality() != null
				&& orgUpdateFunctionalityDto.getFunctionality().getDigitalCapabilities() != null) {
			Map<String, Object> map = new HashMap<>();
			map.put("digitalCapabilities", orgUpdateFunctionalityDto.getFunctionality().getDigitalCapabilities());
			organizationDetailsRepo.update(String.valueOf(customerId), map);
		}

		return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
	}

	@Override
	public String getAgentModule() {
		return "org_update_profile";
	}

}
