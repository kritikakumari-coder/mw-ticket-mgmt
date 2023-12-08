package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.PeriodicRejectionAmountTransferApprovalStatusDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.enums.BORequestType;
import com.finnomo.mw.service.TicketRequest;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PeriodicRejectTransferServiceImpl implements TicketRequest {

	@Value("${mw.bank.payment.url:mw-bank-public}")
	private String url;

	@Autowired
	private WebClient webClient;

	private  String PERIODIC_REJECTED_TXN_COMPLETE = url + "/periodic-rejected-txn/complete";

	public static final String CHANNEL = "channel";
	public static final String LANGUAGE_NAME = "appLanguage";
	public static final String CUSTOMER_ID = "customerId";

	@Override
	@SuppressWarnings("rawtypes")
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		// TODO Auto-generated method stub
		Ticket ticket = agentActionDto.getTicket();
		PeriodicRejectionAmountTransferApprovalStatusDTO reqBody = periodicRejectedTransferDTO(ticket, agentActionDto);
		try {

			log.info(" URL :{}  ", PERIODIC_REJECTED_TXN_COMPLETE);
			ResponseDTO responseDTO = executeUpdateTicket(request, PERIODIC_REJECTED_TXN_COMPLETE, reqBody);
			log.info(" responseDTO from mw payment :{}  ", responseDTO.toString());
			if (responseDTO.getStatusCode() < ResponseCodeConstants.SUCCESS_CODE)
				return responseDTO;

			return responseDTO;
		} catch (Exception e) {
			log.info("Exception caught in bank payment reversal, exception: {}", e.getMessage());
		}
		return null;
	}

	PeriodicRejectionAmountTransferApprovalStatusDTO periodicRejectedTransferDTO(Ticket ticket, AgentActionDto agent) {

		AgentDetail agentDetail = agent.getAgentDetail();

		return PeriodicRejectionAmountTransferApprovalStatusDTO.builder().ticketId(String.valueOf(ticket.getTicketId()))
				.ticketCategory(BORequestType.valueOf(ticket.getTicketCategory())).agentId(agent.getAgentId())
				.agentName(agentDetail.getAgentName()).approveReason(agent.getApproveReason())
				.approveStatus(agent.getApproveStatus()).aprroveComment(agent.getApproveComment())
				.techUserId(ticket.getTechUserId()).referenceId(agentDetail.getAgentLevel().name()).build();
	}

	@SuppressWarnings("rawtypes")
	public ResponseDTO executeUpdateTicket(HttpServletRequest request, String url,
			PeriodicRejectionAmountTransferApprovalStatusDTO preAmountTransferApprovalStatusDTO) {
		ResponseDTO responseEntity;
		try {
			log.info("Executing url :{} with request-body :{}", url, preAmountTransferApprovalStatusDTO);
			responseEntity = webClient.post().uri(url)
					.header(ApplicationConstants.REQUEST_ID, request.getHeader(ApplicationConstants.REQUEST_ID))
					.header(CHANNEL, request.getHeader(ApplicationConstants.CHANNEL))
					.header(LANGUAGE_NAME, request.getHeader(ApplicationConstants.APP_LANG))
					.header(CUSTOMER_ID, request.getHeader(ApplicationConstants.CUSTOMER_ID))
					.bodyValue(preAmountTransferApprovalStatusDTO).exchange().flatMap(response -> {
						return response.bodyToMono(ResponseDTO.class);
					}).block();
		} catch (Exception e) {
			log.error("Error fetching data from core-payment", e);
			responseEntity = ResponseDTO.builder().statusCode(ResponseCodeConstants.FAILURE_CODE).build();
		}
		log.info("response from executeUpdateTicket : {} ", responseEntity);
		return responseEntity;
	}

	@Override
	public String getAgentModule() { 
		return "aml_reject_trasactions_p2b";
	}
}
