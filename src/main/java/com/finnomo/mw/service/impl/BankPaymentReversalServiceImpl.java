package com.finnomo.mw.service.impl;

import java.net.URI;
import java.util.Map.Entry;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections.MapUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.DefaultUriBuilderFactory;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ReversalDto;
import com.finnomo.mw.service.BankPaymentReversalService;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.WebClientUtility;
import com.netflix.hystrix.contrib.javanica.annotation.HystrixCommand;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class BankPaymentReversalServiceImpl implements BankPaymentReversalService{

	@Value("${mw.bank.payment.rest.url:mw-bank-public}")
	private String url;

	@Autowired
	WebClient.Builder webClientBuilder;

	@Autowired
	private WebClientUtility webClientUtility;

	private static final String BANK_REVERSAL_ENDPOINT = "/v1/reversal";

	//@HystrixCommand(fallbackMethod = "grpcFallback")
	@Override
	public ResponseDTO reversalTxn(HttpServletRequest request, ReversalDto reversalDto) {
		try {
			
		String 	token = request.getHeader(ApplicationConstants.X_CORRELATION_ID);
			URI uri = new DefaultUriBuilderFactory(url).builder().path(BANK_REVERSAL_ENDPOINT).build();
			log.info("hitting bank payment reversal API : {}, correlationID : {}", uri,token);
			
			HttpHeaders headers = new HttpHeaders();
			headers.add(ApplicationConstants.REQUEST_ID, request.getHeader(ApplicationConstants.REQUEST_ID));
			ResponseDTO responseDTO = webClientBuilder.build().post().uri(url.concat(BANK_REVERSAL_ENDPOINT))
					.bodyValue(reversalDto).retrieve().bodyToMono(ResponseDTO.class).block();
			webClientUtility.checkCoreException(responseDTO);
			return responseDTO;
		} catch (Exception e) {
			log.info("Exception caught in bank payment reversal, exception: {}", e.getMessage());
		}
		return null;
	}

	public ResponseDTO grpcFallback(HttpServletRequest request, ReversalDto reversalDto) {
		log.info("Fallback occured for requestId : {}, url : {} and transaction id : {}", Utility.getRequestId(request),
				url, reversalDto.getTransactionId());
		return null;
	}

}
