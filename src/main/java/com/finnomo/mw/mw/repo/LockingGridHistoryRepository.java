package com.finnomo.mw.mw.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceGrpc;
import com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceGrpc.LockingGridAuditRepositoryServiceBlockingStub;
import com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditRequest;
import com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditResponse;
import com.finnomo.mw.model.LockGridHistory;
import com.finnomo.mw.utility.CorrelationClientInterceptor;
import com.finnomo.mw.utility.Utility;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class LockingGridHistoryRepository {

	@Value("${mw.registration.url}")
	private String url;

	@Value("${registration.grpc.port}")
	private String port;
	
	@Autowired
	private Utility utility;
	
	public LockGridHistory saveAndFlush(LockGridHistory data) {
		try {
			ObjectMapper mapper = new ObjectMapper();
			String correlationId = utility.getCorrelationIdForNextCall(url);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(url, Integer.valueOf(port)).usePlaintext()
					.intercept(new CorrelationClientInterceptor(correlationId)).build();

			LockingGridAuditRepositoryServiceBlockingStub stub = LockingGridAuditRepositoryServiceGrpc
					.newBlockingStub(channel);

			LockingGridAuditResponse grpcResponse = stub.saveAndFlush(
					LockingGridAuditRequest.newBuilder().setRequestDTO(mapper.writeValueAsString(data)).build());

			channel.shutdown();
			log.info(ApplicationConstants.GRPC_RESPONSE_STATUS, grpcResponse.getStatus());
			return mapper.readValue(grpcResponse.getResponseDTO(), LockGridHistory.class);
		} catch (Exception e) {
			log.error("Error occured while saving request response data");
			return null;
		}
	}
}
