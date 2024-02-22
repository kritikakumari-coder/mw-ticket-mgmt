package com.finnomo.mw.service.impl;

import java.net.URI;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.DefaultUriBuilderFactory;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.LoggerConstants;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.grpc.config.ComparisionData.ComparisionRequest;
import com.finnomo.mw.grpc.config.ComparisionData.ComparisionResponse;
import com.finnomo.mw.grpc.config.ComparisionServiceGrpc;
import com.finnomo.mw.grpc.config.ComparisionServiceGrpc.ComparisionServiceBlockingStub;
import com.finnomo.mw.utility.CorrelationClientInterceptor;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.WebClientUtility;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class CompareDataService {

	@Value("${mw.profile.rest.url}")
	private String url;

	@Autowired
	WebClient.Builder webClientBuilder;

	@Autowired
	private WebClientUtility webClientUtility;
	

	public ResponseDTO getComparisonData(HttpServletRequest request, String ticketId) {
		try {
			URI uri = new DefaultUriBuilderFactory(url).builder().path(ApplicationConstants.COMPARE_DETAILS.concat(ticketId)).build();
			log.info("hitting compare details API : {}", uri);

			HttpHeaders headers = new HttpHeaders();
			headers.add(ApplicationConstants.REQUEST_ID, request.getHeader(ApplicationConstants.REQUEST_ID));
			ResponseDTO responseDTO = webClientBuilder.build().get().uri(uri)
					.headers(httpHeaders -> httpHeaders.addAll(headers)).retrieve().bodyToMono(ResponseDTO.class)
					.block();
			webClientUtility.checkCoreException(responseDTO);
			return responseDTO;
		} catch (Exception e) {
			log.info("Exception caught in imt reversal action, exception: {}", e.getMessage());
			return null;
		}
	}

}
