package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.EnumUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.core.model.AgentLevelData.BORequestType;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.core.repo.AgentLevelDataRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.enums.Channel;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.factory.AgentTypeFactory;
import com.finnomo.mw.factory.TicketRequestFactory;
import com.finnomo.mw.mw.model.MWAgentAccessRights;
import com.finnomo.mw.mw.repo.MWAgentAccessRightsRepository;
import com.finnomo.mw.service.AgentType;
import com.finnomo.mw.service.CoreTicketService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.service.UpdateTicketService;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UpdateTicketServiceImpl implements UpdateTicketService {

	@Autowired
	private CoreTicketService coreTicketService;

	@Autowired
	private TicketRequestFactory ticketRequestFactory;

	@Autowired
	private AgentLevelDataRepository agentLevelDataRepository;

	@Autowired
	private AgentTypeFactory agentTypeFactory;

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Autowired
	private MWAgentAccessRightsRepository agentAccessRightsRepository;

	@Override
	public ResponseDTO updateTicket(HttpServletRequest request, AgentActionDto agentActionDto) {
		log.info("ticket id: {}", agentActionDto.getTicketId());
		Channel channel = Utility.getChannel(request);
		if (!Channel.WEB.equals(channel)) {
			log.info("Invalid Request Code");
			throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}

		Ticket ticket = coreTicketService.getTicket(agentActionDto.getTicketId());
		ValidatorUtility.isNotNull(ticket, ResponseCodeConstants.TICKET_NOT_FOUND);

		if (ApplicationConstants.APPROVED_STATUS.equalsIgnoreCase(ticket.getTicketStatus())) {
			log.info("ticket: {} is already completed", agentActionDto.getTicketId());
			throw new ValidationException(ResponseCodeConstants.TICKET_ALREADY_CLOSED);
		}

		log.info("ticket is valid");
		agentActionDto.setTicket(ticket);

		log.info("Ticket Category");
		TicketRequest ticketRequest = ticketRequestFactory.getInstance(ticket.getTicketCategory());
		ValidatorUtility.isNotNull(ticketRequest, ResponseCodeConstants.INVALID_TICKET_CATEGORY);

		String agentId = Utility.getAgentId(request);
		ValidatorUtility.isNotNull(agentId, ResponseCodeConstants.INVALID_AGENT_ID);

		BORequestType requestType = EnumUtils.getEnum(BORequestType.class, ticket.getTicketCategory());

		MWAgentAccessRights agentAccessRights = agentAccessRightsRepository
				.findFirstByModuleIgnoreCaseAndUserId(requestType.getAgentModule(), agentId);
		ValidatorUtility.isNotNull(agentAccessRights, ResponseCodeConstants.INVALID_AGENT_ID);

		agentActionDto.setAgentId(agentId);

//		Agent Check L1 or L2
		AgentType agentType = agentTypeFactory.getInstance(agentAccessRights.getMakerChecker());

		AgentLevelData agentLevelData = agentType.getAgentLevelData(request, agentActionDto);
		agentLevelData.setModule(requestType);
		agentLevelData.setRecordId(String.valueOf(agentActionDto.getTicketId()));
		agentLevelData.setCustomerId(ticketRequest.getCustomerId(agentActionDto));
		agentLevelData = agentLevelDataRepository.save(agentLevelData);

		Ticket updateTicketRequest = new Ticket(ticket.getTicketId(), ticket.getTechUserId());
		updateTicketRequest.setAgentLevelDataId(String.valueOf(agentLevelData.getAgentLevelId()));

		ResponseDTO responseDTO = null;
		if (agentType.isRequestCompleted(request, agentActionDto)) {
			log.info("request is completed, so updating the ticket and kyc, profile instances");
			updateTicketRequest.setL1Status(agentActionDto.getApproveStatus().name());
			updateTicketRequest.setL2Status(agentActionDto.getApproveStatus().name());
			updateTicketRequest.setTicketStatus(agentActionDto.getApproveStatus().name());
			responseDTO = ticketRequest.takeAction(request, agentActionDto);
		} else {
			updateTicketRequest.setL1Status(agentActionDto.getApproveStatus().name());
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
		}

		coreTicketService.updateTicket(updateTicketRequest);

		return responseDTO;
	}

}
