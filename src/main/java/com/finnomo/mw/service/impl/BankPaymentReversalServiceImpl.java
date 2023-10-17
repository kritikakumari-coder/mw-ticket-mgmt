package com.finnomo.mw.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.ReversalDto;
import com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalResponseDto;
import com.finnomo.mw.grpc.config.ReversalServiceGrpc;
import com.netflix.hystrix.contrib.javanica.annotation.HystrixCommand;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class BankPaymentReversalServiceImpl {

	@Value("${bank.payment.grpc.port:9060}")
	private String port;
	@Value("${mw.bank.payment.url:20.21.217.146}")
	private String url;

	@Autowired
	private ResponseDTOBuilder builder;

	@HystrixCommand(fallbackMethod = "grpcFallback")
	public ResponseDTO reversalTxn(ReversalDto reversalDto) throws Exception {
		try {
			ManagedChannel channel = ManagedChannelBuilder.forAddress(url, Integer.parseInt(port)).usePlaintext()
					.build();
			ReversalServiceGrpc.ReversalServiceBlockingStub stub = ReversalServiceGrpc.newBlockingStub(channel);
//			ReversalResponseDto response = stub.reversalTxn(reversalDto);
//			ResponseDTO resp = builder.build(response.getStatusCode(), response.getMessage());
			channel.shutdown();
//			return resp;
			return null;
		} catch (Exception e) {
			log.error("exception in : reversalTxn : {}", e.getMessage());
			return null;
		}
	}

}
