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
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.TicketAttachment;
import com.finnomo.mw.dto.UpdateAccountStatusDTO;
import com.finnomo.mw.grpc.UpdateAccountService.MessageResponse;
import com.finnomo.mw.grpc.UpdateAccountService.UserAccountStatusUpdateRequest;
import com.finnomo.mw.grpc.UserAccountServiceGrpc;
import com.finnomo.mw.grpc.UserAccountServiceGrpc.UserAccountServiceBlockingStub;
import com.finnomo.mw.service.CoreTicketService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class UpgradeAccountServiceRequest implements TicketRequest {

	@Autowired
	private CoreTicketService coreTicketService;

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;
	
	@Value("${mw.registration.url}")
	String registrationUrl;
	
	@Value("${registration.grpc.port}")
	String grpcPort;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		try {
//		UpdateAccountStatusDTO updateAccountDTO = null;
//		ObjectMapper mapper = new ObjectMapper();
//		Ticket ticket = coreTicketService.getTicket(agentActionDto.getTicketId());
//		Set<TicketAttachment> ticketSet = ticket.getUserTicketRemarks().getRemarks().get(0).getTicketAttachments();
//		for (TicketAttachment element : ticketSet) {
//			if (element instanceof TicketAttachment) {
//				TicketAttachment ticketDataElement = element;
//				updateAccountDTO = Utility.getTicketData(ticketDataElement.getTicketData(),
//						UpdateAccountStatusDTO.class);
//			}
//		}
//		if (updateAccountDTO == null) {
//			log.error("No existing L1 agent request found for ticketId : {}", agentActionDto.getTicketId());
//			return responseDTOBuilder.build(ResponseCodeConstants.NO_DATA_FOUND_CODE);
//		}
		ManagedChannel channel = ManagedChannelBuilder.forAddress(registrationUrl, Integer.valueOf(grpcPort)).usePlaintext().build();
//
		UserAccountServiceBlockingStub stub = UserAccountServiceGrpc.newBlockingStub(channel);
//
//		MessageResponse grpcResponse = stub.performUserStatusUpdateAction(UserAccountStatusUpdateRequest.newBuilder()
//				.setMobile(updateAccountDTO.getMobile()).setAgentLevelDataId(Long.valueOf(ticket.getAgentLevelDataId()))
//				.setIsActive(updateAccountDTO.getIsActive() == null ? true : false)
//				.setAgentId(agentActionDto.getAgentId()).setApproveReason(agentActionDto.getApproveReason())
//				.setApproveStatus(agentActionDto.getApproveStatus().name())
//				.setAprroveComment(agentActionDto.getApproveComment())
//				.setAgentName(updateAccountDTO.getAgentName() == null ? "" : updateAccountDTO.getAgentName())
//				.setRequestType(updateAccountDTO.getRequestType().name()).setUserType(updateAccountDTO.getUserType())
//				.setIscheckerReqd(updateAccountDTO.getIscheckerReqd())
//				.setUserTypeCheck(updateAccountDTO.getUserTypeCheck().name())
//				.setUserSubType(updateAccountDTO.getUserSubType().name())
//				.setLockType(updateAccountDTO.getLockType().name())
//				.setTicketId(String.valueOf(agentActionDto.getTicketId())).build());
//		log.info("Sending grpc call with data : {}",mapper.writeValueAsString(grpcResponse));
		MessageResponse grpcResponse = stub.performUserStatusUpdateAction(UserAccountStatusUpdateRequest.newBuilder()
				.setMobile("9905663459").setAgentLevelDataId(25l)
				.setIsActive(false)
				.setAgentId("xyz").setApproveReason("xyz")
				.setApproveStatus("SUCCESS")
				.setAprroveComment("COMMENTS")
				.setAgentName("")
				.setRequestType("DELINK").setUserType("CUSTOMER")
				.setIscheckerReqd(false)
				.setUserTypeCheck("SELF")
				.setUserSubType("CHECKER")
				.setLockType("LOCK")
				.setTicketId("123").build());
		channel.shutdown();
		log.info("Response from registration grpc service : {}", grpcResponse.getMessage());
		MessageResponse response = MessageResponse.newBuilder().setMessageCode(grpcResponse.getMessageCode())
				.setMessage(grpcResponse.getMessage()).setStatus(grpcResponse.getStatus()).build();
		return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE, response.getMessage());
		}
		catch (Exception e) {
			log.error("Error while performing take action for update account status : {}", e.getMessage());
			return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
		}
	}

}
