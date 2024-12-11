package com.finnomo.mw.service.impl;

import java.util.Arrays;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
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
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.BulkReKycTicketDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class BulkReKycTicketRequest implements TicketRequest {
	
	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;
	
	@Value("${registration.url}")
	String registrationUrl;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {

		try
		{
			if(!(ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus()) || ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())))
			{
				log.info("approvedStatus is neither Success not Failure");
				throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
			}
			
			Ticket ticket = agentActionDto.getTicket();
			BulkReKycTicketDTO bulkReKycTicketDTO = Utility.getObjectFromTicketData(ticket.getTicketData(), BulkReKycTicketDTO.class);
			bulkReKycTicketDTO.setTicketStatus(agentActionDto.getApproveStatus().name());
			
			ValidatorUtility.isNotNull(bulkReKycTicketDTO, ResponseCodeConstants.NO_DATA_FOUND_CODE);
			log.info("bulkReKycTicketDTO : {}",bulkReKycTicketDTO);
			RestTemplate restTemplate = new RestTemplate();
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
			headers.add("Channel", "WEB");
			HttpEntity<Object> entity = new HttpEntity<>(bulkReKycTicketDTO, headers);
			ResponseEntity<ResponseDTO> processReKycResponse = restTemplate.postForEntity(
					registrationUrl + APIConstants.API_VERSIONING + APIConstants.PROCESS_REKYC, entity,
					ResponseDTO.class);
			log.info("response from registration : {}", processReKycResponse.getBody());
			ResponseDTO resp = processReKycResponse.getBody();
			return resp;

		}
		catch (Exception e) {
			log.info("Exception occurred in takeAction of BulkReKycTicketRequest : {}", ExceptionUtils.getStackTrace(e));
			return responseDTOBuilder.build(ResponseCodeConstants.FAILURE_CODE );
		}
	}

	@Override
	public String getAgentModule() {
		return "BULK_REKYC";
	}

}
