package com.finnomo.mw.mw.repo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.dto.NotificationMessageLogger;
import com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest;
import com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse;
import com.finnomo.mw.grpc.config.NotificationMessageServiceGrpc;
import com.finnomo.mw.grpc.config.NotificationMessageServiceGrpc.NotificationMessageServiceBlockingStub;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class NotificationMessageLoggerRepository {

	@Value("${mw.notification.url}")
	private String url;

	@Value("${notification.grpc.port}")
	private String port;
	
	public NotificationMessageLogger findByCustomerIdAndTxnTypeAndStatusAndIsActive(String customerId, String txnType,
			String status, Boolean valueOf) {
		NotificationMessageLogger response = null;
		try {
			ObjectMapper mapper = new ObjectMapper();
			ManagedChannel channel = ManagedChannelBuilder.forAddress(url, Integer.valueOf(port)).usePlaintext()
					.build();

			NotificationMessageServiceBlockingStub stub = NotificationMessageServiceGrpc.newBlockingStub(channel);

			NotificationMessageResponse grpcResponse = stub.findByCustomerIdAndTransactionTypeAndStatusAndIsActive(
					NotificationMessageRequest.newBuilder().setCustomerId(customerId).setTxnType(txnType).setStatus(status).setIsActive(String.valueOf(valueOf)).build());

			channel.shutdown();
			log.info(ApplicationConstants.GRPC_RESPONSE_STATUS, grpcResponse.getStatus());
			response = mapper.readValue(grpcResponse.getResponseDTO(), NotificationMessageLogger.class);
			return response;
		} catch (Exception e) {
			log.error("Error occured while fetching notification message logger data for customer id : {}", customerId);
			return null;
		}
	}
	
	public NotificationMessageLogger update(NotificationMessageLogger data, Boolean isActive) {
		NotificationMessageLogger response = null;
		try {
			ObjectMapper mapper = new ObjectMapper();
			ManagedChannel channel = ManagedChannelBuilder.forAddress(url, Integer.valueOf(port)).usePlaintext()
					.build();

			NotificationMessageServiceBlockingStub stub = NotificationMessageServiceGrpc.newBlockingStub(channel);

			NotificationMessageResponse grpcResponse = stub.update(
					NotificationMessageRequest.newBuilder().setNotificationMessageDTO(mapper.writeValueAsString(data))
							.setIsActive(String.valueOf(isActive)).build());
			channel.shutdown();
			log.info(ApplicationConstants.GRPC_RESPONSE_STATUS, grpcResponse.getStatus());
			response = mapper.readValue(grpcResponse.getResponseDTO(), NotificationMessageLogger.class);
			return response;
		}
		catch(Exception e) {
			log.error("Error occured while fetching notification message logger data for customer id : {}", data.getCustomerId());
			return null;
		}
	}
}
