package com.finnomo.mw.config;

import java.util.UUID;

import javax.servlet.http.HttpServletRequest;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.ExchangeFunction;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

/**
 * @author sagar.kalra
 */
@Configuration
@Slf4j
public class CorrelationIdHeaderPassingFilter implements ExchangeFilterFunction {

	private static final String CORRELATION_ID = "X-CorrelationID";

	@Override
	public Mono<ClientResponse> filter(ClientRequest request, ExchangeFunction next) {
        return next.exchange(ClientRequest.from(request).headers(headers -> {
            HttpServletRequest servletRequest = getRequest();
            String token;
            if (servletRequest == null)
                token =   UUID.randomUUID().toString() ;
            else
                token = servletRequest.getHeader(CORRELATION_ID);
            log.info("correlation id to pass  in next call is : "+token);
            headers.set(CORRELATION_ID, token);
        }).build());
    }

	private static HttpServletRequest getRequest() {
		try {
			return ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
		} catch (Exception e) {
			log.info("This is cron request");
		}
		return null;
	}
}
