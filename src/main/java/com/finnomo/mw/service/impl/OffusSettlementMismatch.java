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
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.OffUsFileTicketActionRequestDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OffusSettlementMismatch implements TicketRequest {

	@Value("${payment.url}")
	String paymentUrl;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		log.info(APIConstants.CHECK_VALIDATE_OFFUS_FILE_TICKET_ACTION + "from ticket service ticket_id: {}"
				+ agentActionDto.getTicketId());
		RestTemplate restTemplate = new RestTemplate();
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
		headers.add("Channel", "WEB");
		OffUsFileTicketActionRequestDTO requestDto = Utility.getObjectFromTicketData(
				agentActionDto.getTicket().getTicketData(),
				OffUsFileTicketActionRequestDTO.class);
		HttpEntity<Object> entity = new HttpEntity<>(requestDto, headers);
		ResponseEntity<ResponseDTO> offusResponseEntity;
		String url = paymentUrl + APIConstants.API_VERSIONING + APIConstants.CHECK_VALIDATE_OFFUS_FILE_TICKET_ACTION;
		offusResponseEntity = restTemplate.postForEntity(url, entity, ResponseDTO.class);
		log.info("response from registration : {}", offusResponseEntity.getBody());
		return ResponseDTO.builder().statusCode(ResponseCodeConstants.SUCCESS_CODE).build();
	}

	@Override
	public String getAgentModule() {
		return "view_and_approve_transactions";
	}

}
