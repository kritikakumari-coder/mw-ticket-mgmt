package com.finnomo.mw.config;

import java.time.LocalDateTime;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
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
				token = "CRON" + LocalDateTime.now().toString();
			else
				token = servletRequest.getHeader(CORRELATION_ID);
			headers.set(CORRELATION_ID, token);
		}).build());
	}

	private static HttpServletRequest getRequest() {
		try {
			return ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
		} catch (Exception e) {
			log.error("error in getRequest :{}, {}", e.getMessage(), ExceptionUtils.getStackTrace(e));
		}
		return null;
	}
}
