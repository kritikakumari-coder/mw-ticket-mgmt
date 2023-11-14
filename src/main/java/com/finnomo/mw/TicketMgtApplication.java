package com.finnomo.mw;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.circuitbreaker.EnableCircuitBreaker;
import org.springframework.cloud.netflix.hystrix.dashboard.EnableHystrixDashboard;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.web.reactive.function.client.WebClient;

import com.finnomo.mw.config.CorrelationIdHeaderPassingFilter;

@EnableCircuitBreaker
@EnableHystrixDashboard
@SpringBootApplication
@EnableAsync
public class TicketMgtApplication {

	@Value("${auth.username}")
	String username;

	@Value("${auth.password}")
	String password;

	@Bean
//	@LoadBalanced
	public WebClient.Builder getWebClientBuilder() {
		return WebClient.builder().filter(new CorrelationIdHeaderPassingFilter())
				.defaultHeaders(header -> header.setBasicAuth(username, password));

	}

	@Bean
	public WebClient webClient() {
		return WebClient.builder().defaultHeaders(header -> header.setBasicAuth(username, password))
				.filter(new CorrelationIdHeaderPassingFilter()).build();
	}

	public static void main(String[] args) {
		SpringApplication.run(TicketMgtApplication.class, args);
	}

}
