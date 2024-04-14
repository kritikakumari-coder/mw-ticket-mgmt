package com.finnomo.mw.config;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.MDC;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.filter.OncePerRequestFilter;

import lombok.EqualsAndHashCode;

/**
 * @author sagar.kalra
 */

@Configuration
@EqualsAndHashCode(callSuper = false)
public class CorelationIdLoggingFilter extends OncePerRequestFilter {

	public static final String CORRELATION_ID = "X-CorrelationID";

	@Override
	protected void doFilterInternal(final HttpServletRequest request, final HttpServletResponse response,
			final FilterChain chain) throws java.io.IOException, ServletException {
		try {
			if(request.getRequestURI().contains("/actuator/health")) {
				chain.doFilter(request, response);
			} else {
				final String token = extractToken(request);
				MDC.put(CORRELATION_ID, token);
				response.addHeader(CORRELATION_ID, token);
				chain.doFilter(request, response);
			}
		} finally {
			MDC.remove(CORRELATION_ID);
		}
	}

	@Bean
	public FilterRegistrationBean<CorelationIdLoggingFilter> servletRegistrationBean() {
		final FilterRegistrationBean<CorelationIdLoggingFilter> registrationBean = new FilterRegistrationBean<>();
		final CorelationIdLoggingFilter log4jMDCFilterFilter = new CorelationIdLoggingFilter();
		registrationBean.setFilter(log4jMDCFilterFilter);
		registrationBean.setOrder(2);
		return registrationBean;
	}

	private String extractToken(final HttpServletRequest request) {
		return request.getHeader(CORRELATION_ID);
	}

	@Override
	protected boolean isAsyncDispatch(final HttpServletRequest request) {
		return false;
	}

	@Override
	protected boolean shouldNotFilterErrorDispatch() {
		return false;
	}

}