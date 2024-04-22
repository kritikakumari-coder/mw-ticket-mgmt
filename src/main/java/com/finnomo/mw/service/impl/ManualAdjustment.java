package com.finnomo.mw.service.impl;

import java.util.Arrays;

import javax.servlet.http.HttpServletRequest;

import com.finnomo.mw.constants.ApplicationConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.finnomo.mw.constants.APIConstants;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.CompleteManualAdjReqDTO;
import com.finnomo.mw.dto.ManualAdjustmentTicketDto;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ManualAdjustment implements TicketRequest {

	@Value("${wps.url}")
	private String wpsUrl;
	@Autowired
	private Utility utility;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		RestTemplate restTemplate = new RestTemplate();
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
		String correlationId = utility.getCorrelationIdForNextCall(wpsUrl);
		headers.add(ApplicationConstants.X_CORRELATION_ID,correlationId);
		headers.add("Channel", "WEB");
		ManualAdjustmentTicketDto ticketData = Utility
				.getObjectFromTicketData(agentActionDto.getTicket().getTicketData(), ManualAdjustmentTicketDto.class);
		CompleteManualAdjReqDTO requestDto = ticketData.getData();
		requestDto.setTicketStatus(agentActionDto.getApproveStatus().name());
		HttpEntity<Object> entity = new HttpEntity<>(requestDto, headers);
		ResponseEntity<ResponseDTO> releaseTicketResponse;
		String url = wpsUrl + APIConstants.API_WEB_VERSIONING + APIConstants.MANUAL_ADJUSTMENT + APIConstants.COMPLETE;
		releaseTicketResponse = restTemplate.postForEntity(url, entity, ResponseDTO.class);
		log.info("response from registration : {}", releaseTicketResponse.getBody());
		ResponseDTO resp = releaseTicketResponse.getBody();
		return resp;
	}

	@Override
	public String getAgentModule() {
		// TODO Auto-generated method stub
		return "change_status_for_pending_transaction";
	}

}
