package com.finnomo.mw.service.impl;

import com.finnomo.mw.constants.APIConstants;
import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AuthReversalTicketDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;

@Service
@Slf4j
public class AuthorizationReversalImpl implements TicketRequest {

    public static final String EXT_M_2_P_REVERSAL = "/ext/m2p/reversal";
    public static final String M_2_P = "M2P";
    @Value("${wps.url}")
    private String wpsUrl;

    @Override
    public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
        headers.add(ApplicationConstants.CHANNEL, M_2_P);
        headers.add(ApplicationConstants.X_CORRELATION_ID,request.getHeader(ApplicationConstants.X_CORRELATION_ID) );
        AuthReversalTicketDTO reversalTicketDTO = AuthReversalTicketDTO.builder()
                .ticketId(agentActionDto.getTicketId())
                .build();
        HttpEntity<Object> entity = new HttpEntity<>(reversalTicketDTO, headers);
        ResponseEntity<ResponseDTO> releaseTicketResponse;
        String url = wpsUrl + APIConstants.API_WEB_VERSIONING + EXT_M_2_P_REVERSAL;
        releaseTicketResponse = restTemplate.postForEntity(url, entity, ResponseDTO.class);
        log.info("response from registration : {}", releaseTicketResponse.getBody());
        return releaseTicketResponse.getBody();
    }

    @Override
    public String getAgentModule() {
        return "view_and_approve_transactions";
    }
}
