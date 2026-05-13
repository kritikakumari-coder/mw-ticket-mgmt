package com.finnomo.mw.mw.repo;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.enums.LockEventType;
import com.finnomo.mw.grpc.config.LockingGridRepositoryServiceGrpc;
import com.finnomo.mw.grpc.config.LockingGridRepositoryServiceGrpc.LockingGridRepositoryServiceBlockingStub;
import com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest;
import com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse;
import com.finnomo.mw.model.LockingGrid;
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
public class LockingGridRepository {

	@Value("${mw.registration.url}")
	private String url;

	@Value("${registration.grpc.port}")
	private String port;
	@Autowired
	private Utility utility;

	public List<LockingGrid> findAllByCustomerIdOrderByCreationTimestampDesc(Long customerId) {
		List<LockingGrid> response = new ArrayList<>();
		try {
			ObjectMapper mapper = new ObjectMapper();
			String correlationId = utility.getCorrelationIdForNextCall(url);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(url, Integer.valueOf(port)).usePlaintext()
					.intercept(new CorrelationClientInterceptor(correlationId)).build();

			LockingGridRepositoryServiceBlockingStub stub = LockingGridRepositoryServiceGrpc.newBlockingStub(channel);

			LockingGridResponse grpcResponse = stub.findAllByCustomerIdOrderByCreationTimestampDesc(
					LockingGridRequest.newBuilder().setCustomerId(customerId).build());

			channel.shutdown();
			log.info(ApplicationConstants.GRPC_RESPONSE_STATUS, grpcResponse.getStatus());
			int resultSize = grpcResponse.getResponseDTOListCount();
			for (int i = 0; i < resultSize; i++) {
				response.add(mapper.readValue(grpcResponse.getResponseDTOList(i), LockingGrid.class));
			}
			return response;
		} catch (Exception e) {
			log.error("Error occured while fetching locking grid data for customer id : {}", customerId);
			return response;
		}
	}

	public LockingGrid saveAndFlush(LockingGrid data) {
		try {
			ObjectMapper mapper = new ObjectMapper();
			String correlationId = utility.getCorrelationIdForNextCall(url);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(url, Integer.valueOf(port)).usePlaintext()
					.intercept(new CorrelationClientInterceptor(correlationId)).build();

			LockingGridRepositoryServiceBlockingStub stub = LockingGridRepositoryServiceGrpc.newBlockingStub(channel);

			LockingGridResponse grpcResponse = stub.saveAndFlush(
					LockingGridRequest.newBuilder().setRequestDTO(mapper.writeValueAsString(data)).build());

			channel.shutdown();
			log.info(ApplicationConstants.GRPC_RESPONSE_STATUS, grpcResponse.getStatus());
			return mapper.readValue(grpcResponse.getResponseDTO(), LockingGrid.class);
		} catch (Exception e) {
			log.error("Error occured while saving request response data");
			return null;
		}
	}

	public List<LockingGrid> findAllByCustomerIdAndLockEventType(Long customerId,
			LockEventType lockEventFromUnockEvent) {
		List<LockingGrid> response = new ArrayList<>();
		try {
			ObjectMapper mapper = new ObjectMapper();
			String correlationId = utility.getCorrelationIdForNextCall(url);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(url, Integer.valueOf(port)).usePlaintext()
					.intercept(new CorrelationClientInterceptor(correlationId)).build();

			LockingGridRepositoryServiceBlockingStub stub = LockingGridRepositoryServiceGrpc.newBlockingStub(channel);

			LockingGridResponse grpcResponse = stub.findAllByCustomerIdOrderByCreationTimestampDesc(
					LockingGridRequest.newBuilder().setCustomerId(customerId)
							.setLockEventFromUnockEvent(lockEventFromUnockEvent.name()).build());

			channel.shutdown();
			log.info(ApplicationConstants.GRPC_RESPONSE_STATUS, grpcResponse.getStatus());
			int resultSize = grpcResponse.getResponseDTOListCount();
			for (int i = 0; i < resultSize; i++) {
				response.add(mapper.readValue(grpcResponse.getResponseDTOList(i), LockingGrid.class));
			}
			return response.stream().filter(lockGrid -> lockGrid.getLockEventType().equals(lockEventFromUnockEvent)).collect(Collectors.toList());
		} catch (Exception e) {
			log.error("Error occured while fetching locking grid data for customer id : {}", customerId);
			return response;
		}
	}

	public List<LockingGrid> saveAll(List<LockingGrid> data) {
		List<LockingGrid> response = new ArrayList<>();
		try {
			
			ObjectMapper mapper = new ObjectMapper();
			String correlationId = utility.getCorrelationIdForNextCall(url);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(url, Integer.valueOf(port)).usePlaintext()
					.intercept(new CorrelationClientInterceptor(correlationId)).build();
			
			LockingGridRequest.Builder request = LockingGridRequest.newBuilder();
			
			for (LockingGrid reqResLog : data) {
				request.addRequestDTOList(mapper.writeValueAsString(reqResLog));
			}
			
			LockingGridRepositoryServiceBlockingStub stub = LockingGridRepositoryServiceGrpc
					.newBlockingStub(channel);
			
			LockingGridResponse grpcResponse = stub.saveAll(request.build());
			
			channel.shutdown();
			log.info(ApplicationConstants.GRPC_RESPONSE_STATUS, grpcResponse.getStatus());
			int resultSize = grpcResponse.getResponseDTOListCount();
			for (int i = 0; i < resultSize; i++) {
				response.add(mapper.readValue(grpcResponse.getResponseDTOList(i), LockingGrid.class));
			}
			return response;
			
			
		} catch (Exception e) {
			log.error("Error occured while saving request response data");
			return response;
		}
	}

	public void deleteAll(List<LockingGrid> lockGrid) {
		try {
			ObjectMapper mapper = new ObjectMapper();
			String correlationId = utility.getCorrelationIdForNextCall(url);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(url, Integer.valueOf(port)).usePlaintext()
					.intercept(new CorrelationClientInterceptor(correlationId)).build();
			
			LockingGridRequest.Builder request = LockingGridRequest.newBuilder();
			
			for (LockingGrid reqResLog : lockGrid) {
				request.addRequestDTOList(mapper.writeValueAsString(reqResLog));
			}
			
			LockingGridRepositoryServiceBlockingStub stub = LockingGridRepositoryServiceGrpc
					.newBlockingStub(channel);
			
			LockingGridResponse grpcResponse = stub.deleteAll(request.build());
			
			channel.shutdown();
			log.info(ApplicationConstants.GRPC_RESPONSE_STATUS, grpcResponse.getStatus());
		} catch (Exception e) {
			log.error("unlockGrid Error:{}", e);
		}
	}
}
