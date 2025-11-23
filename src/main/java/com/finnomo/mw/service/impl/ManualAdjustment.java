package com.finnomo.mw.service.impl;

import java.util.Arrays;

import javax.servlet.http.HttpServletRequest;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.*;
import com.finnomo.mw.enums.TicketStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.finnomo.mw.constants.APIConstants;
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
    @Autowired
    private ResponseDTOBuilder responseDTOBuilder;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
        log.info("Inside Manual Adjustment Ticket take action with agentActionDto :{}", agentActionDto);
		RestTemplate restTemplate = new RestTemplate();
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
		String correlationId = utility.getCorrelationIdForNextCall(wpsUrl);
		headers.add(ApplicationConstants.X_CORRELATION_ID,correlationId);
		headers.add("Channel", "WEB");
		CompleteManualAdjReqDTO requestDto = new CompleteManualAdjReqDTO();
        requestDto.setTicketId(String.valueOf(agentActionDto.getTicketId()));
		requestDto.setTicketStatus(agentActionDto.getApproveStatus().name());
        requestDto.setComment(agentActionDto.getApproveComment());
		HttpEntity<Object> entity = new HttpEntity<>(requestDto, headers);
		ResponseEntity<ResponseDTO> releaseTicketResponse;
		String url = wpsUrl + APIConstants.API_WEB_VERSIONING + APIConstants.MANUAL_ADJUSTMENT + APIConstants.COMPLETE;
		releaseTicketResponse = restTemplate.postForEntity(url, entity, ResponseDTO.class);

        if (releaseTicketResponse.getStatusCode().is2xxSuccessful() && releaseTicketResponse.getBody() != null) {
            log.info("response from wps manual Adjustment: {}", releaseTicketResponse.getBody());
            return releaseTicketResponse.getBody();
        } else {
            log.info("Manual Adjustment Complete API call failed. Status: {}, Body: {}",
                    releaseTicketResponse.getStatusCode(),
                    releaseTicketResponse.getBody());
            return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
        }
	}

	@Override
	public String getAgentModule() {
		// TODO Auto-generated method stub
		return "manual_adjustment";
	}

}
