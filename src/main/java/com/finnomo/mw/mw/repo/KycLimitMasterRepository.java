package com.finnomo.mw.mw.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.LoggerConstants;
import com.finnomo.mw.core.model.CustomerKyc.KycType;
import com.finnomo.mw.core.model.CustomerProfile.UserSubType;
import com.finnomo.mw.core.model.CustomerProfile.UserType;
import com.finnomo.mw.dto.KycLimitMaster;
import com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceGrpc;
import com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceGrpc.KycLimitMasterRepositoryServiceBlockingStub;
import com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterRequest;
import com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterResponse;
import com.finnomo.mw.utility.CorrelationClientInterceptor;
import com.finnomo.mw.utility.Utility;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class KycLimitMasterRepository {

	@Value("${mw.profile.url}")
	private String url;

	@Value("${profile.grpc.port}")
	private String port;
	
	@Autowired
	private Utility utility;

	public KycLimitMaster findByUserTypeAndUserSubTypeAndKycType(UserType userType, UserSubType userSubType,
			KycType kycType) {

		try {
			ObjectMapper mapper = new ObjectMapper();
			String correlationId = utility.getCorrelationIdForNextCall(url);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(url, Integer.valueOf(port)).usePlaintext()
					.intercept(new CorrelationClientInterceptor(correlationId)).build();

			KycLimitMasterRepositoryServiceBlockingStub stub = KycLimitMasterRepositoryServiceGrpc
					.newBlockingStub(channel);

			KycLimitMasterResponse grpcResponse = stub.findByUserTypeAndUserSubTypeAndKycType(
					KycLimitMasterRequest.newBuilder().setUserType(userType.name()).setUserSubType(userSubType.name())
							.setKycType(kycType.name()).build());

			channel.shutdown();
			log.info(LoggerConstants.GRPC_RESPONSE_STATUS, grpcResponse.getStatus());
			return mapper.readValue(grpcResponse.getResponseDTO(), KycLimitMaster.class);
		} catch (Exception e) {
			log.error(
					"Error occured while fetching kyc limit details for user type : {}, user sub type : {} and kyc type : {}",
					userType.name(), userSubType.name(), kycType.name());
			return null;
		}
	}

}
