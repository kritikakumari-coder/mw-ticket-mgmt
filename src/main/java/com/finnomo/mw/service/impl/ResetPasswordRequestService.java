package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.ResetPasscodeDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.grpc.config.ResetPasswordServiceGrpc;
import com.finnomo.mw.grpc.config.ResetPasswordServiceGrpc.ResetPasswordServiceBlockingStub;
import com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordRequest;
import com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordResponse;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.CorrelationClientInterceptor;
import com.finnomo.mw.utility.One97PayWalletWebEncription;
import com.finnomo.mw.utility.Utility;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ResetPasswordRequestService implements TicketRequest{

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Value("${mw.registration.url}")
	String registrationUrl;

	@Value("${registration.grpc.port}")
	String grpcPort;
	@Autowired
	private Utility utility;
	
	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		try {
			ResetPasscodeDTO resetPass = null;
			ObjectMapper mapper = new ObjectMapper();
			if (!ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
				log.info("status is not success, so returning back");
				return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
			}

			log.info("Fetching ticket attachment for ticket id : {}", agentActionDto.getTicketId());
			Ticket ticket = agentActionDto.getTicket();
			log.info("Ticket data fetch successful");
			String ticketData = ticket.getTicketData();
			resetPass = Utility.getTicketData(One97PayWalletWebEncription.decrypt(ticketData), ResetPasscodeDTO.class);
			if (resetPass == null) {
				log.error("No existing L1 agent request found for ticketId : {}", agentActionDto.getTicketId());
				return responseDTOBuilder.build(ResponseCodeConstants.NO_DATA_FOUND_CODE);
			}
			String correlationId = utility.getCorrelationIdForNextCall(registrationUrl);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(registrationUrl, Integer.valueOf(grpcPort))
					.usePlaintext().intercept(new CorrelationClientInterceptor(correlationId)).build();
			ResetPasswordServiceBlockingStub stub = ResetPasswordServiceGrpc.newBlockingStub(channel);
			ResetPasswordResponse grpcResponse = stub.processUpdateRequest(ResetPasswordRequest.newBuilder()
					.setRequestId("111").setCustomerMobile(resetPass.getMobile())
					.setResetPasscodeDTO(mapper.writeValueAsString(resetPass)).build());
			channel.shutdown();
			log.info("Response from GRPC update call", grpcResponse.getStatus());
			return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE, ResponseCodeConstants.SUCCESS_STATUS);
		}
		catch(Exception e) {
			log.error("Error while performing take action for update account status : {}", e.getMessage());
			return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
		}
		
	}

	@Override
	public String getAgentModule() {
		return "reset_passcode";
	}

}
