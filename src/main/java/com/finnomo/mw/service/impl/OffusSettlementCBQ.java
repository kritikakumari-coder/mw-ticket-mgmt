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
import com.finnomo.mw.dto.ReleaseRequestDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OffusSettlementCBQ implements TicketRequest {

	@Value("${payment.url}")
	String paymentUrl;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		return ResponseDTO.builder().statusCode(ResponseCodeConstants.SUCCESS_CODE).build();
	}

	@Override
	public String getAgentModule() {
		return "view_and_approve_transactions";
	}

}
