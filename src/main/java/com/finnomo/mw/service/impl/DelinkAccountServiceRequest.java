package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.DelinkRequestDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.enums.Channel;
import com.finnomo.mw.grpc.config.DelinkAccountServiceGrpc;
import com.finnomo.mw.grpc.config.DelinkAccountServiceGrpc.DelinkAccountServiceBlockingStub;
import com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkMessageResponse;
import com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkRequest;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.CorrelationClientInterceptor;
import com.finnomo.mw.utility.One97PayWalletWebEncription;
import com.finnomo.mw.utility.Utility;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class DelinkAccountServiceRequest implements TicketRequest {


	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;
	@Value("${mw.profile.url}")
	String registrationUrl;

	@Value("${profile.grpc.port}")
	String grpcPort;
	@Autowired
	private Utility utility;
	

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		DelinkRequestDTO delinkAccountDTO = null;
		try {
			log.info("Taking action on ticket id : {}", agentActionDto.getTicketId());
			if (!ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
				log.info("status is not success, so returning back");
				return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
			}
			log.info("Fetching ticket attachment for ticket id : {}", agentActionDto.getTicketId());
			Ticket ticket = agentActionDto.getTicket();
			log.info("Ticket data fetch successful");
			String ticketData = One97PayWalletWebEncription.decrypt(ticket.getTicketData());
			log.info("Successfully decoded ticket data for ticket ID : {}", agentActionDto.getTicketId());
			delinkAccountDTO = Utility.getTicketData(ticketData, DelinkRequestDTO.class);
			if (delinkAccountDTO == null) {
				log.error("No existing L1 agent request found for ticketId : {}", agentActionDto.getTicketId());
				return responseDTOBuilder.build(ResponseCodeConstants.NO_DATA_FOUND_CODE);
			}
			String correlationId = utility.getCorrelationIdForNextCall(registrationUrl);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(registrationUrl, Integer.valueOf(grpcPort))
					.usePlaintext().intercept(new CorrelationClientInterceptor(correlationId)).build();
			log.info("creating grpc channel : {}", channel);
			DelinkAccountServiceBlockingStub stub = DelinkAccountServiceGrpc.newBlockingStub(channel);
			
			DelinkMessageResponse grpcResponse = stub.performAction(DelinkRequest.newBuilder()
					.setMobile(delinkAccountDTO.getMobile()).setResidentId(delinkAccountDTO.getResidentId())
					.setAgentLevelDataId(Long.valueOf(ticket.getAgentLevelDataId()))
					.setApproveReason(agentActionDto.getApproveReason())
					.setApproveStatus(agentActionDto.getApproveStatus().name())
					.setApproveComment(agentActionDto.getApproveComment()).setChannel(Channel.WEB.name()).build());
			channel.shutdown();
			log.info("Response from profile grpc service : {}", grpcResponse.getMessage());
			DelinkMessageResponse response = DelinkMessageResponse.newBuilder().setMessageCode(grpcResponse.getMessageCode())
					.setMessage(grpcResponse.getMessage()).setStatus(grpcResponse.getStatus()).build();
			
			return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE, response.getMessage());
		} catch (Exception e) {
			log.error("Exception occurred: {}", e.getMessage());
			return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
		}

	}

	@Override
	public String getAgentModule() {
		return "delink_account";
	}
}
