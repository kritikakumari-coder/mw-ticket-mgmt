package com.finnomo.mw.service.impl;

import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.ClaimAccountDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.TicketAttachment;
import com.finnomo.mw.grpc.ClaimAccountServiceGrpc;
import com.finnomo.mw.grpc.ClaimAccountServiceGrpc.ClaimAccountServiceBlockingStub;
import com.finnomo.mw.grpc.ClaimAccountServiceOuterClass.ClaimAccountRequest;
import com.finnomo.mw.grpc.ClaimAccountServiceOuterClass.MessageResponse;
import com.finnomo.mw.service.CoreTicketService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ClaimAccountServiceRequest implements TicketRequest {

	@Autowired
	private CoreTicketService coreTicketService;
	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;
	@Value("${mw.profile.url}")
	String registrationUrl;

	@Value("${profile.grpc.port}")
	String grpcPort;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		ClaimAccountDTO claimAccountDTO = null;
		ObjectMapper mapper = new ObjectMapper();
		try {
			
			log.info("Fetching ticket attachment for ticket id : {}",agentActionDto.getTicketId());
			Ticket ticket = coreTicketService.getTicket(agentActionDto.getTicketId());
			Set<TicketAttachment> ticketSet = ticket.getUserTicketRemarks().getRemarks().get(0).getTicketAttachments();
			for (TicketAttachment element : ticketSet) {
				if (element instanceof TicketAttachment) {
					TicketAttachment ticketDataElement = element;
					claimAccountDTO = Utility.getTicketData(ticketDataElement.getTicketData(), ClaimAccountDTO.class);
				}
			}
			if (claimAccountDTO == null) {
				log.error("No existing L1 agent request found for ticketId : {}", agentActionDto.getTicketId());
				return responseDTOBuilder.build(ResponseCodeConstants.NO_DATA_FOUND_CODE);
			}
			ManagedChannel channel = ManagedChannelBuilder.forAddress(registrationUrl, Integer.valueOf(grpcPort))
					.usePlaintext().build();

			ClaimAccountServiceBlockingStub stub = ClaimAccountServiceGrpc.newBlockingStub(channel);

			MessageResponse grpcResponse = stub
					.performGrpcAction(ClaimAccountRequest.newBuilder().setMobile(claimAccountDTO.getMobile())
							.setAgentId(agentActionDto.getAgentId()).setApproveReason(agentActionDto.getApproveReason())
							.setApproveStatus(agentActionDto.getApproveStatus().name())
							.setApproveComment(agentActionDto.getApproveComment()).setRid(claimAccountDTO.getRid())
							.setRidType(claimAccountDTO.getRidType().name()).setMobile(claimAccountDTO.getMobile())
							.setUpdateMobileNo(claimAccountDTO.getUpdateMobileNo())
							.setRequestType(claimAccountDTO.getRequestType().name())
							.setUserType(claimAccountDTO.getUserType().name())

							.setUserSubType(claimAccountDTO.getUserSubType().name()).build());
			log.info("Sending grpc call with data : {}",mapper.writeValueAsString(grpcResponse));
			channel.shutdown();
			log.info("Response from profile grpc service : {}", grpcResponse.getMessage());
			MessageResponse response = MessageResponse.newBuilder().setMessageCode(grpcResponse.getMessageCode())
					.setMessage(grpcResponse.getMessage()).setStatus(grpcResponse.getStatus()).build();
			return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE, response.getMessage());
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