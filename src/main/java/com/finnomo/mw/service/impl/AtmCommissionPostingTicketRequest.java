package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.RolesAccessMapping.TicketStatus;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.CompleteCommissionPostingDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.service.CompleteAtmTxnDisputeService;
import com.finnomo.mw.service.TicketRequest;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class AtmCommissionPostingTicketRequest implements TicketRequest {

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
		// close ticket before completing txn

		CompleteCommissionPostingDTO commissionPostingDTO = CompleteCommissionPostingDTO.builder()
				.agentId(agentActionDto.getAgentId()).agentName(agentActionDto.getAgentDetail().getAgentName())
				.comment(agentActionDto.getApproveComment()).ticketId(String.valueOf(agentActionDto.getTicketId()))
				.transactionId(agentActionDto.getTicket().getOrderId()).ticketStatus(TicketStatus.CLOSED).build();
		ResponseDTO responseDTO = completeAtmTxnDisputeService.completeAtmCommisionPosting(commissionPostingDTO);

		// open ticket if failure
		if (responseDTO.getStatusCode() != ResponseCodeConstants.SUCCESS_CODE) {
			Ticket ticket = agentActionDto.getTicket();
			ticket.setTicketStatus(TicketStatus.PENDING.name());
		}
		return responseDTO;
	}

	@Override
	public String getAgentModule() {
		return "atm_commission_posting";
	}

}
