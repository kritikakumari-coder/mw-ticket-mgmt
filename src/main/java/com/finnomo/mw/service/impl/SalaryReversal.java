package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.finnomo.mw.constants.APIConstants;
import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.enums.TransactionStatus;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ReversalDto;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.DateUtility;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class SalaryReversal implements TicketRequest {

	@Value("${mw.payment.grpc.url}")
	String paymentUrl;

	@Value("${payment.grpc.port}")
	String grpcPort;
	@Autowired
	private Utility utility;
	@Value("${payment.url}")
	String mwPaymentUrl;
	@Autowired
	private WebClient webClient;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		Ticket ticket = agentActionDto.getTicket();
		ReversalDto reversalDto = Utility.getObjectFromTicketData(ticket.getTicketData(), ReversalDto.class);
		ValidatorUtility.isNotNull(reversalDto, ResponseCodeConstants.NO_DATA_FOUND_CODE);

		AgentDetail agentDetail = agentActionDto.getAgentDetail();
		reversalDto.setL2AgentId(String.valueOf(agentDetail.getAgentDetailId()));
		reversalDto.setL2AgentName(agentDetail.getAgentName());
		reversalDto.setL2ApproveComment(agentActionDto.getApproveComment());
		reversalDto.setL2ApproveStatus(agentActionDto.getApproveStatus().name());
		reversalDto.setL2ApproveDateTime(DateUtility.getCurrentTimeStamp());
		if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus()))
			reversalDto.setTxnStatus(TransactionStatus.SUCCESS);
		else
			reversalDto.setTxnStatus(TransactionStatus.FAILURE);
		ResponseDTO responseEntity = null;
		try {

			String mwPayment = mwPaymentUrl + APIConstants.API_VERSIONING + APIConstants.REVERSAL_TICKET;

			log.info("Executing url :{} with body : {}", mwPayment, reversalDto);
			responseEntity = webClient.post().uri(mwPayment)
					.header(ApplicationConstants.CHANNEL, ApplicationConstants.WEB)
					.bodyValue(reversalDto).exchange().flatMap(res -> {
						return res.bodyToMono(ResponseDTO.class);
					}).block();
		} catch (Exception e) {
			log.error("Error fetching data from payment", e);
			responseEntity.setStatusCode(ResponseCodeConstants.EXCEPTION_CODE);
		}
		log.info("response from Core : {} ", responseEntity);
		return responseEntity;

	}

	@Override
	public String getAgentModule() {
		return "reversal_disbursement_initiation";
	}

}
