package com.finnomo.mw.config;

import java.net.URI;
import java.util.UUID;

import org.slf4j.MDC;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.ExchangeFunction;

import com.finnomo.mw.constants.ApplicationConstants;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

/**
 * @author sagar.kalra
 */
@Configuration
@Slf4j
public class CorrelationIdHeaderPassingFilter implements ExchangeFilterFunction {


	@Override
	public Mono<ClientResponse> filter(ClientRequest request, ExchangeFunction next) {
		URI requestUri = request.url();
		return next.exchange(ClientRequest.from(request).headers(headers -> {
			String token = getCorrelationIdForNextCall(requestUri.toString());

			headers.set(ApplicationConstants.CORRELATION_ID_FOR_LOGGING, token);
			log.info("Calling URI : {} with correlation id to pass  in next call is : {}", requestUri, token);

		}).build());
	}

	public String getCorrelationIdForNextCall(String microServiceName) {
		String token = MDC.get(ApplicationConstants.CORRELATION_ID_FOR_LOGGING);
		if (token == null) {
			token = UUID.randomUUID().toString();
			MDC.put(ApplicationConstants.CORRELATION_ID_FOR_LOGGING, token);
		}
		log.info("microservice called is : {} with correlation id to pass  in next call is : {}", microServiceName,
				token);
		return token;
	}
}
