package com.finnomo.mw.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.finnomo.mw.constants.LoggerConstants;
import com.finnomo.mw.dto.CompleteAtmTxnDisputeDTO;
import com.finnomo.mw.dto.CompleteCommissionPostingDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest;
import com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse;
import com.finnomo.mw.grpc.config.CompleteAtmTxnDisputeServiceGrpc;
import com.finnomo.mw.grpc.config.CompleteAtmTxnDisputeServiceGrpc.CompleteAtmTxnDisputeServiceBlockingStub;
import com.finnomo.mw.utility.CorrelationClientInterceptor;
import com.finnomo.mw.utility.Utility;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component

public class CompleteAtmTxnDisputeService {
	@Value("${mw.atm.url}")
	private String url;

	@Value("${atm.grpc.port}")
	private String port;
	@Autowired
	private Utility utility;

	public ResponseDTO completeAtmTxnDispute(CompleteAtmTxnDisputeDTO completeAtmTxnDisputeDTO)

	{
		try {
			log.info("GRPC call to ATM service; url: {}", url);
			String correlationId = utility.getCorrelationIdForNextCall(url);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(url, Integer.valueOf(port)).usePlaintext()
					.intercept(new CorrelationClientInterceptor(correlationId)).build();

			CompleteAtmTxnDisputeServiceBlockingStub stub = CompleteAtmTxnDisputeServiceGrpc.newBlockingStub(channel);
			String data = Utility.getString(completeAtmTxnDisputeDTO);

			CompleteAtmTxnDisputeResponse grpcResponse = stub
					.completeAtmTxnDispute(CompleteAtmTxnDisputeRequest.newBuilder().setData(data).build());
			log.info("Response fron ATM service: {}", grpcResponse);
			channel.shutdown();
			log.info(LoggerConstants.GRPC_RESPONSE_STATUS, grpcResponse.getStatus());
			return Utility.getObject(grpcResponse.getData(), ResponseDTO.class);
		} catch (Exception e) {
			log.info("Exception occured: {} ; message: {}", e, e.getMessage());
			return null;
		}

	}

	public ResponseDTO completeAtmCommisionPosting(CompleteCommissionPostingDTO completeCommissionPostingDTO)

	{
		try {
			String correlationId = utility.getCorrelationIdForNextCall(url);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(url, Integer.valueOf(port)).usePlaintext()
					.intercept(new CorrelationClientInterceptor(correlationId)).build();

			CompleteAtmTxnDisputeServiceBlockingStub stub = CompleteAtmTxnDisputeServiceGrpc.newBlockingStub(channel);
			String data = Utility.getString(completeCommissionPostingDTO);

			CompleteAtmTxnDisputeResponse grpcResponse = stub
					.completeAtmComissionPosting(CompleteAtmTxnDisputeRequest.newBuilder().setData(data).build());

			channel.shutdown();
			log.info(LoggerConstants.GRPC_RESPONSE_STATUS, grpcResponse.getStatus());

			return Utility.getObject(grpcResponse.getData(), ResponseDTO.class);
		} catch (Exception e) {
			return null;
		}

	}

}