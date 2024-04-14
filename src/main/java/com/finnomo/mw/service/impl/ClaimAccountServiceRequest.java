package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.ClaimAccountDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.grpc.config.ClaimAccountServiceGrpc;
import com.finnomo.mw.grpc.config.ClaimAccountServiceGrpc.ClaimAccountServiceBlockingStub;
import com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountMessageResponse;
import com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountRequest;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.CorrelationClientInterceptor;
import com.finnomo.mw.utility.One97PayWalletWebEncription;
import com.finnomo.mw.utility.Utility;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ClaimAccountServiceRequest implements TicketRequest {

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
		ClaimAccountDTO claimAccountDTO = null;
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
			claimAccountDTO = Utility.getTicketData(ticketData, ClaimAccountDTO.class);
			if (claimAccountDTO == null) {
				log.error("No existing L1 agent request found for ticketId : {}", agentActionDto.getTicketId());
				return responseDTOBuilder.build(ResponseCodeConstants.NO_DATA_FOUND_CODE);
			}
			String correlationId = utility.getCorrelationIdForNextCall(registrationUrl);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(registrationUrl, Integer.valueOf(grpcPort))
					.usePlaintext().intercept(new CorrelationClientInterceptor(correlationId)).build();

			ClaimAccountServiceBlockingStub stub = ClaimAccountServiceGrpc.newBlockingStub(channel);

			ClaimAccountMessageResponse grpcResponse = stub
					.performGrpcAction(ClaimAccountRequest.newBuilder().setMobile(claimAccountDTO.getMobile())
							.setAgentId(agentActionDto.getAgentId()).setApproveReason(agentActionDto.getApproveReason())
							.setApproveStatus(agentActionDto.getApproveStatus().name())
							.setApproveComment(agentActionDto.getApproveComment()).setRid(claimAccountDTO.getRid())
							.setRidType(claimAccountDTO.getRidType().name()).setMobile(claimAccountDTO.getMobile())
							.setUpdateMobileNo(claimAccountDTO.getUpdateMobileNo())
							.setRequestType(claimAccountDTO.getRequestType().name())
							.setUserType(claimAccountDTO.getUserType().name())

							.setUserSubType(claimAccountDTO.getUserSubType().name()).build());
			channel.shutdown();
			log.info("Response from profile grpc service : {}", grpcResponse.getMessageCode());
			return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE, grpcResponse.getMessage());
		} catch (Exception e) {
			log.error("Exception occurred: {}", e);
			return null;
		}

	}

	@Override
	public String getAgentModule() {
		return "claim_account";
	}
}