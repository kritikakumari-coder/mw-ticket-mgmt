package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.grpc.ClaimAccountServiceGrpc;
import com.finnomo.mw.grpc.ClaimAccountServiceGrpc.ClaimAccountServiceBlockingStub;
import com.finnomo.mw.grpc.ClaimAccountServiceOuterClass.ClaimAccountRequest;
import com.finnomo.mw.grpc.ClaimAccountServiceOuterClass.MessageResponse;
import com.finnomo.mw.service.TicketRequest;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

@Service
public class ClaimAccountServiceRequest implements TicketRequest {

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	public ResponseDTO xyz() {
		ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 9090).usePlaintext().build();

		ClaimAccountServiceBlockingStub stub = ClaimAccountServiceGrpc.newBlockingStub(channel);

		MessageResponse grpcResponse = stub.performGrpcAction(ClaimAccountRequest.newBuilder().setMobile("9905663459")
				.setApproveReason("testing").setApproveStatus("SUCCESS").setApproveComment("GRPC DONE")
				.setAgentName("gaurav").setRequestType("CLAIM_ACCOUNT").setUserType("CHECKER").setUserSubType("SELF")
				.setAgentId("18").build());

		channel.shutdown();

		// String message = grpcResponse.getMessage();
		MessageResponse response = MessageResponse.newBuilder().setMessageCode(grpcResponse.getMessageCode())
				.setMessage(grpcResponse.getMessage()).setStatus(grpcResponse.getStatus()).build();
		return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE, response.getMessage());
	}

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		return null;
	}

}