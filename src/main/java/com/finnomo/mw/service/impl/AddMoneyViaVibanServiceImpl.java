package com.finnomo.mw.service.impl;

import java.util.Arrays;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.finnomo.mw.constants.APIConstants;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.service.TicketRequest;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class AddMoneyViaVibanServiceImpl implements TicketRequest {

	@Value("${bank.payment.url}")
	String bankPaymentUrl;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		try {
			RestTemplate restTemplate = new RestTemplate();
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
			headers.add("Channel", "WEB");
			HttpEntity<Object> entity = new HttpEntity<>(agentActionDto.getTicket(), headers);
			ResponseEntity<ResponseDTO> addMoneyResponseEntity = restTemplate
					.postForEntity(bankPaymentUrl + APIConstants.API_WEB_VERSIONING
							+ APIConstants.TXN_COMPLETION_ADD_MONEY, entity, ResponseDTO.class);
			log.info("response from registration : {}", addMoneyResponseEntity.getBody());
			ResponseDTO resp = addMoneyResponseEntity.getBody();
			return resp;
		} catch (Exception e) {
			log.info("exception in updating AddMoneyViaViban : {}", e.getMessage());
			return null;
		}
	}

	@Override
	public String getAgentModule() {
		return "view_and_approve_transactions";
	}

}
