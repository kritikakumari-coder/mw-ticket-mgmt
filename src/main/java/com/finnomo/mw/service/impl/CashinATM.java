package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.CompleteAtmTxnDisputeDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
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
		if (!ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			log.info("status is not success, so returning back");
			return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
		}

		Ticket ticket = agentActionDto.getTicket();
		String ticketData = One97PayWalletWebEncription.decrypt(ticket.getTicketData());
		CompleteAtmTxnDisputeDTO completeAtmTxnDisputeDTO = Utility.getTicketData(ticketData,
				CompleteAtmTxnDisputeDTO.class);

		ValidatorUtility.isNotNull(completeAtmTxnDisputeDTO, ResponseCodeConstants.NO_DATA_FOUND_CODE);
		return completeAtmTxnDisputeService.completeAtmTxnDispute(completeAtmTxnDisputeDTO);
	}

	@Override
	public String getAgentModule() {
		return "ticket_action_on_cashin_atm";

	}

}
