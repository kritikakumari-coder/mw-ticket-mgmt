package com.finnomo.mw.mw.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.LoggerConstants;
import com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceGrpc;
import com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceGrpc.RequestResponseLoggerRepositoryServiceBlockingStub;
import com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest;
import com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse;
import com.finnomo.mw.model.MWRequestResponseLogger;
import com.finnomo.mw.utility.CorrelationClientInterceptor;
import com.finnomo.mw.utility.Utility;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;

/**
 * @author sagar.kalra
 */

@Slf4j
@Component
public class MWRequestResponseRepository{

	@Value("${mw.registration.url}")
	private String url;

	@Value("${registration.grpc.port}")
	private String port;
	@Autowired
	private Utility utility;
	
	public MWRequestResponseLogger findFirstByOriginalMessageId(String messageId) {
		try {
			ObjectMapper mapper = new ObjectMapper();
			String correlationId = utility.getCorrelationIdForNextCall(url);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(url, Integer.valueOf(port)).usePlaintext()
					.intercept(new CorrelationClientInterceptor(correlationId)).build();


			RequestResponseLoggerRepositoryServiceBlockingStub stub = RequestResponseLoggerRepositoryServiceGrpc
					.newBlockingStub(channel);

			RequestResponseLoggerResponse grpcResponse = stub
					.findFirstByOriginalMessageId(RequestResponseLoggerRequest
							.newBuilder().setMessageId(messageId).build());

			channel.shutdown();
			log.info(LoggerConstants.GRPC_RESPONSE_STATUS, grpcResponse.getStatus());
			return mapper.readValue(grpcResponse.getLoggerResponse(), MWRequestResponseLogger.class);
		} catch (Exception e) {
			log.error("Error occured while fetching notification for message id : {}", messageId);
			return null;
		}
	}
	
	public MWRequestResponseLogger save(MWRequestResponseLogger data) {
		try {
			ObjectMapper mapper = new ObjectMapper();
			String correlationId = utility.getCorrelationIdForNextCall(url);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(url, Integer.valueOf(port)).usePlaintext()
					.intercept(new CorrelationClientInterceptor(correlationId)).build();


			RequestResponseLoggerRepositoryServiceBlockingStub stub = RequestResponseLoggerRepositoryServiceGrpc
					.newBlockingStub(channel);

			RequestResponseLoggerResponse grpcResponse = stub.save(
					RequestResponseLoggerRequest.newBuilder().setRequestDTO(mapper.writeValueAsString(data)).build());

			channel.shutdown();
			log.info(LoggerConstants.GRPC_RESPONSE_STATUS, grpcResponse.getStatus());
			return mapper.readValue(grpcResponse.getLoggerResponse(), MWRequestResponseLogger.class);
		} catch (Exception e) {
			log.error("Error occured while saving request response data");
			return null;
		}
	}
}
