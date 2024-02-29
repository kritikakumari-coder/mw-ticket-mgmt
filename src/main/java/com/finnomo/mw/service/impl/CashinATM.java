package com.finnomo.mw.service.impl;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.CompleteAtmTxnDisputeDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.mw.repo.AgentAccessRightsRepository;
import com.finnomo.mw.service.CompleteAtmTxnDisputeService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.One97PayWalletWebEncription;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class CashinATM implements TicketRequest {

	@Autowired
	ResponseDTOBuilder responseDTOBuilder;

	@Autowired
	private CompleteAtmTxnDisputeService completeAtmTxnDisputeService;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		log.info("Taking action on ticket id : {}", agentActionDto.getTicketId());
		String ticketData = One97PayWalletWebEncription.decrypt(agentActionDto.getTicketData());
		CompleteAtmTxnDisputeDTO completeAtmTxnDisputeDTO = Utility.getTicketData(ticketData,
				CompleteAtmTxnDisputeDTO.class);
		log.info("CompleteAtmTxnDisputeDTO: {}", completeAtmTxnDisputeDTO);
		ValidatorUtility.isNotNull(completeAtmTxnDisputeDTO, ResponseCodeConstants.NO_DATA_FOUND_CODE);
		return completeAtmTxnDisputeService.completeAtmTxnDispute(completeAtmTxnDisputeDTO);
	}

	@Override
	public String getAgentModule() {
		String rights1 = "ticket_action_on_cashin_atm";
		String rights2 = "ticket_view_cashout_atm";
		String rights3 = "co_dispute_or_unknown_status_ticket_creation_option";
		List<String> rightsList = List.of(rights1, rights2, rights3);
		return String.join(ApplicationConstants.COMMA, rightsList);
	}

}
