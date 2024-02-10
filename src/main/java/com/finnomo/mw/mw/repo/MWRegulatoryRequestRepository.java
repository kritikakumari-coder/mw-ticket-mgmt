package com.finnomo.mw.mw.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.LoggerConstants;
import com.finnomo.mw.enums.ActionType;
import com.finnomo.mw.enums.RegulatoryRequestType;
import com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest;
import com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse;
import com.finnomo.mw.grpc.config.RegulatoryRequestRepositoryServiceGrpc;
import com.finnomo.mw.grpc.config.RegulatoryRequestRepositoryServiceGrpc.RegulatoryRequestRepositoryServiceBlockingStub;
import com.finnomo.mw.model.MWRegulatoryRequest;
import com.finnomo.mw.utility.CorrelationClientInterceptor;
import com.finnomo.mw.utility.Utility;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class MWRegulatoryRequestRepository {

	@Value("${mw.registration.url}")
	private String url;

	@Value("${registration.grpc.port}")
	private String port;
	@Autowired
	private Utility utility;

	public MWRegulatoryRequest findFirstByCustomerIdAndActionAndRegulatoryRequestType(Long customerId,
			ActionType action, RegulatoryRequestType requestType) {
		try {
			ObjectMapper mapper = new ObjectMapper();
			String correlationId = utility.getCorrelationIdForNextCall(url);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(url, Integer.valueOf(port)).usePlaintext()
					.intercept(new CorrelationClientInterceptor(correlationId)).build();

			RegulatoryRequestRepositoryServiceBlockingStub stub = RegulatoryRequestRepositoryServiceGrpc
					.newBlockingStub(channel);

			RegulatoryResponse grpcResponse = stub.findFirstByCustomerIdAndActionAndRegulatoryRequestType(
					RegulatoryRequest.newBuilder().setCustomerId(String.valueOf(customerId)).setAction(action.name())
							.setRegistration(requestType.name()).build());

			channel.shutdown();
			log.info(LoggerConstants.GRPC_RESPONSE_STATUS, grpcResponse.getStatus());
			return mapper.readValue(grpcResponse.getRegulatoryRequest(), MWRegulatoryRequest.class);
		} catch (Exception e) {
			log.error("Error occured while fetching notification device registration for device id : {}", customerId);
			return null;
		}
	}

	public MWRegulatoryRequest findByCustomerIdAndAction(Long customerId, ActionType action) {
		try {
			ObjectMapper mapper = new ObjectMapper();
			String correlationId = utility.getCorrelationIdForNextCall(url);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(url, Integer.valueOf(port)).usePlaintext()
					.intercept(new CorrelationClientInterceptor(correlationId)).build();

			RegulatoryRequestRepositoryServiceBlockingStub stub = RegulatoryRequestRepositoryServiceGrpc
					.newBlockingStub(channel);

			RegulatoryResponse grpcResponse = stub.findByCustomerIdAndAction(RegulatoryRequest.newBuilder()
					.setCustomerId(String.valueOf(customerId)).setAction(action.name()).build());

			channel.shutdown();
			log.info(LoggerConstants.GRPC_RESPONSE_STATUS, grpcResponse.getStatus());
			return mapper.readValue(grpcResponse.getRegulatoryRequest(), MWRegulatoryRequest.class);
		} catch (Exception e) {
			log.error("Error occured while fetching notification device registration for device id : {}", customerId);
			return null;
		}
	}

	public MWRegulatoryRequest save(MWRegulatoryRequest mwRegulatoryRequest) {
		try {
			ObjectMapper mapper = new ObjectMapper();
			String correlationId = utility.getCorrelationIdForNextCall(url);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(url, Integer.valueOf(port)).usePlaintext()
					.intercept(new CorrelationClientInterceptor(correlationId)).build();

			RegulatoryRequestRepositoryServiceBlockingStub stub = RegulatoryRequestRepositoryServiceGrpc
					.newBlockingStub(channel);

			RegulatoryResponse grpcResponse = stub.save(RegulatoryRequest.newBuilder()
					.setRequestDto(mapper.writeValueAsString(mwRegulatoryRequest)).build());

			channel.shutdown();
			log.info(LoggerConstants.GRPC_RESPONSE_STATUS, grpcResponse.getStatus());
			return mapper.readValue(grpcResponse.getRegulatoryRequest(), MWRegulatoryRequest.class);
		} catch (Exception e) {
			log.error("Error occured while fetching notification device registration for customer id : {}",
					mwRegulatoryRequest.getCustomerId());
			return null;
		}
	}
}
