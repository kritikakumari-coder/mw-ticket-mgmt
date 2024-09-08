package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.enums.TransactionStatus;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ReversalDto;
import com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcGrpc;
import com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcGrpc.ReversalCommonServiceGrpcBlockingStub;
import com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcRequest;
import com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcResponse;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.CorrelationClientInterceptor;
import com.finnomo.mw.utility.DateUtility;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class P2PInwardTransferReversalService implements TicketRequest{

	@Value("${mw.payment.grpc.url}")
	String paymentUrl;

	@Value("${payment.grpc.port}")
	String grpcPort;
	
	@Autowired
	private Utility utility;
	
	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		ResponseDTO response = null;
		ObjectMapper mapper = new ObjectMapper();
		Ticket ticket = agentActionDto.getTicket();
		log.info("fetching ticket data for ticket id : {}", agentActionDto.getTicketId());
		ReversalDto reversalDto = Utility.getObjectFromTicketData(ticket.getTicketData(), ReversalDto.class);
		try {
			log.info("Successfully fetched ticket data : {}", mapper.writeValueAsString(reversalDto));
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
			log.info("Reversal dto created : {}",mapper.writeValueAsString(reversalDto));
			String correlationId = utility.getCorrelationIdForNextCall(paymentUrl);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(paymentUrl, Integer.valueOf(grpcPort))
					.usePlaintext().intercept(new CorrelationClientInterceptor(correlationId)).build();
			log.info("creating grpc channel : {}", channel);
			ReversalCommonServiceGrpcBlockingStub stub = ReversalCommonServiceGrpcGrpc.newBlockingStub(channel);

			ReversalCommonServiceGrpcResponse grpcResponse = stub.completeTxnReversal(ReversalCommonServiceGrpcRequest
					.newBuilder().setRequestDTO(mapper.writeValueAsString(reversalDto)).build());
			channel.shutdown();
			log.info("Grpc call to payment service done.");
			response = mapper.readValue(grpcResponse.getResponseDTO(), ResponseDTO.class);
			log.info("Response code from profile grpc service : {}", response.getStatusCode());
		} catch (Exception e) {
			log.error("Error while taking action on transaction id : {} and transaction type : {} with exception : {}",
					reversalDto.getTransactionId(), reversalDto.getTransactionType(), ExceptionUtils.getStackTrace(e));
			return null;
		}
		return response;
	}

	@Override
	public String getAgentModule() {
		return "change_ticket_status";
	}

}
