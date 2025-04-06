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
import com.finnomo.mw.service.TicketRequest;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class AtnResolutionTicketRequest implements TicketRequest{
	
	@Autowired
	ResponseDTOBuilder responseDTOBuilder;
	
	@Value("${bank.payment.url}")
	String bankPaymentUrl;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {

		if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus()))
		{
			log.info("ticket is approved, going to call bank payment for further action.");
			try {
				RestTemplate restTemplate = new RestTemplate();
				HttpHeaders headers = new HttpHeaders();
				headers.setContentType(MediaType.APPLICATION_JSON);
				headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
				headers.add("Channel", "WEB");
				HttpEntity<Object> entity = new HttpEntity<>(agentActionDto.getTicketId(), headers);
				ResponseEntity<ResponseDTO> atnResolutionResponseEntity = restTemplate
						.postForEntity(bankPaymentUrl + APIConstants.API_VERSIONING
								+ APIConstants.ATN_RESOLUTION, entity, ResponseDTO.class);
				log.info("response from bank payment : {}", atnResolutionResponseEntity);
			} catch (Exception e) {
				log.info("exception in updating AddMoneyViaViban : {}", e.getMessage());
			}
		}
		return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
	}

	@Override
	public String getAgentModule() {
		// TODO Auto-generated method stub
		return "ADD_MONEY_CONDITION_RESOLUTION";
	}

}
