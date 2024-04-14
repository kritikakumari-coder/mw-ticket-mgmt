package com.finnomo.mw.service.impl;

import java.util.Arrays;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.APIConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.RfiForTicketDTO;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class QcbTechTicketRequest implements TicketRequest {

	@Autowired
	CoreTicketServiceImpl coreTicketService;
	
	@Autowired
	ResponseDTOBuilder responseDTOBuilder;
	
	@Autowired
	private ObjectMapper mapper;

	@Value("${registration.url}")
	String registrationUrl;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		try {
			Ticket ticket = coreTicketService.getTicket(agentActionDto.getTicketId());
			String customerId = ticket.getCustomerId();
			RfiForTicketDTO amlDTO = agentActionDto.getAmlForTicketDTO();
			RestTemplate restTemplate = new RestTemplate();
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
			headers.add("Channel", "WEB");
			HttpEntity<Object> entity = new HttpEntity<>(amlDTO, headers);
			ResponseEntity<ResponseDTO> qcbResponseEntity;
			String url = registrationUrl + APIConstants.API_VERSIONING + APIConstants.QCB;
			if (agentActionDto.getApproveStatus() != ApprovalStatus.SUCCESS) {
				url += APIConstants.REJECT + "/" + customerId;
			} else {
				url += APIConstants.APPROVE + "/" +  customerId;
			}
			qcbResponseEntity = restTemplate.postForEntity(url, entity, ResponseDTO.class);
			log.info("response from registration : {}", qcbResponseEntity.getBody());
			ResponseDTO resp = qcbResponseEntity.getBody();
			if(!ObjectUtils.isEmpty(resp) && resp.getData() != null) {
				log.info("Putting qcb request details in ticket data : {}",resp.getData());
				ticket.setTicketData(Utility.encrypt(mapper.writeValueAsString(resp.getData())));
				coreTicketService.updateTicket(ticket);
				log.info("QCB response data saved successfully.");
			}
			return resp;
		} catch (Exception e) {

			log.error("exception in action, {}",e.getMessage());
			log.debug("exception in action, {}",ExceptionUtils.getStackTrace(e));
			return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
		}
	}

	@Override
	public String getAgentModule() {
		return "qcb_rejection_registration_view_and_approve";
	}

}
