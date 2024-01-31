package com.finnomo.mw.config;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.ExchangeFunction;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.utility.Utility;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

/**
 * @author sagar.kalra
 */
@Configuration
@Slf4j
public class CorrelationIdHeaderPassingFilter implements ExchangeFilterFunction {

	
	@Autowired
	private Utility utility;

	@Override
	public Mono<ClientResponse> filter(ClientRequest request, ExchangeFunction next) {
		URI requestUri = request.url();
		return next.exchange(ClientRequest.from(request).headers(headers -> {
			String token = utility.getCorrelationIdForNextCall(requestUri.toString());

			headers.set(ApplicationConstants.CORRELATION_ID_FOR_LOGGING, token);
			log.info("Calling URI : {} with correlation id to pass  in next call is : {}", requestUri, token);

		}).build());
	}

}
