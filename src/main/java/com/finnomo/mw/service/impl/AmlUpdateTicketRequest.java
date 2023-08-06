package com.finnomo.mw.service.impl;

import java.util.Arrays;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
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
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.RfiForTicketDTO;
import com.finnomo.mw.service.TicketRequest;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class AmlUpdateTicketRequest implements TicketRequest {

	@Value("${registration.url}")
	String registrationUrl;
	
	@Autowired
	ResponseDTOBuilder responseDTOBuilder;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		try {
			if(agentActionDto.getApproveStatus() != ApprovalStatus.SUCCESS) {
				return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
			}
			RfiForTicketDTO amlDTO = agentActionDto.getAmlForTicketDTO();
			RestTemplate restTemplate = new RestTemplate();
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
			headers.add("Channel", "WEB");
			HttpEntity<Object> entity = new HttpEntity<>(amlDTO, headers);
			ResponseEntity<ResponseDTO> qcbResponseEntity = restTemplate.postForEntity(
					registrationUrl + APIConstants.API_VERSIONING + APIConstants.AML_RFI_TICKET, entity,
					ResponseDTO.class);
			log.info("response from registration : {}", qcbResponseEntity.getBody());
			ResponseDTO resp = qcbResponseEntity.getBody();
			return resp;
		} catch (Exception e) {
			log.info("exception while calling registration : {}", e.getMessage());
			return null;
		}
	}

	@Override
	public String getAgentModule() {
		// TODO Auto-generated method stub
		return "aml_tickets";
	}

}
