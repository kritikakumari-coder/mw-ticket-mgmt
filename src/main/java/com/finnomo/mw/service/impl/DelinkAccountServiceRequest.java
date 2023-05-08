package com.finnomo.mw.service.impl;

import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.DelinkRequestDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.TicketAttachment;
import com.finnomo.mw.enums.Channel;
import com.finnomo.mw.grpc.DelinkAccountServiceGrpc;
import com.finnomo.mw.grpc.DelinkAccountServiceGrpc.DelinkAccountServiceBlockingStub;
import com.finnomo.mw.grpc.DelinkAccountServiceOuterClass.DelinkRequest;
import com.finnomo.mw.grpc.DelinkAccountServiceOuterClass.MessageResponse;
import com.finnomo.mw.service.CoreTicketService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class DelinkAccountServiceRequest implements TicketRequest {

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
		DelinkRequestDTO delinkAccountDTO = null;
		ObjectMapper mapper = new ObjectMapper();
		mapper.setVisibility(PropertyAccessor.FIELD, Visibility.ANY);
		try {
			log.info("Fetching ticket attachment for ticket id : {}", agentActionDto.getTicketId());
			Ticket ticket = coreTicketService.getTicket(agentActionDto.getTicketId());
			log.info("Ticket data fetch successful");
			Set<TicketAttachment> ticketSet = ticket.getUserTicketRemarks().getRemarks().get(0).getTicketAttachments();
			for (TicketAttachment element : ticketSet) {
				if (element instanceof TicketAttachment) {
					TicketAttachment ticketDataElement = element;
					delinkAccountDTO = Utility.getTicketData(ticketDataElement.getTicketData(), DelinkRequestDTO.class);
					log.info("Ticket attachment values for ticket ID : {} id : {}", agentActionDto.getTicketId(),
							mapper.writeValueAsString(delinkAccountDTO));
				}
			}
			if (delinkAccountDTO == null) {
				log.error("No existing L1 agent request found for ticketId : {}", agentActionDto.getTicketId());
				return responseDTOBuilder.build(ResponseCodeConstants.NO_DATA_FOUND_CODE);
			}
			log.info("Gaurav creating grpc channel delink dto : {}", mapper.writeValueAsString(delinkAccountDTO));
			ManagedChannel channel = ManagedChannelBuilder.forAddress(registrationUrl, Integer.valueOf(grpcPort))
					.usePlaintext().build();
			log.info("Gaurav creating grpc channel name : {}", channel);
			log.info("Gaurav creating grpc to string : {}", mapper.writeValueAsString(channel));
			log.info("gaurav channel printed successfully");
			DelinkAccountServiceBlockingStub stub = DelinkAccountServiceGrpc.newBlockingStub(channel);
			log.info("gaurav stub printed successfully : {}", mapper.writeValueAsString(stub));
			MessageResponse grpcResponse = stub.performAction(DelinkRequest.newBuilder()
					.setMobile(delinkAccountDTO.getMobile()).setResidentId(delinkAccountDTO.getResidentId())
					.setAgentLevelDataId(Long.valueOf(ticket.getAgentLevelDataId()))
					.setApproveReason(agentActionDto.getApproveReason())
					.setApproveStatus(agentActionDto.getApproveStatus().name())
					.setApproveComment(agentActionDto.getApproveComment()).setChannel(Channel.WEB.name()).build());
			log.info("Sending grpc call with data : {}", mapper.writeValueAsString(grpcResponse));
			channel.shutdown();
			log.info("Response from profile grpc service : {}", grpcResponse.getMessage());
			MessageResponse response = MessageResponse.newBuilder().setMessageCode(grpcResponse.getMessageCode())
					.setMessage(grpcResponse.getMessage()).setStatus(grpcResponse.getStatus()).build();
			
			return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE, response.getMessage());
		} catch (Exception e) {
			log.error("Gaurav Exception occurred: {}", e.getMessage());
			return null;
		}

	}
}
