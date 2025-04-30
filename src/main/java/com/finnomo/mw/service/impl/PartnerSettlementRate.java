package com.finnomo.mw.service.impl;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.log;

import java.util.Arrays;
import java.util.List;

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
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.PartnerSettlementRateDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.UpdateAccountStatusDTO;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.One97PayWalletWebEncription;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PartnerSettlementRate implements TicketRequest{
	
	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;
	
	@Value("${mw.imt.payment.url}")
	private String mwImtPaymentUrl;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		log.info("Taking action on ticket id : {}", agentActionDto.getTicketId());
		if (!ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			log.info("status is not success, so returning back");
			return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
		}
		String ticketData = One97PayWalletWebEncription.decrypt(agentActionDto.getTicket().getTicketData());
		log.info("Successfully decoded ticket data for ticket id : {}",agentActionDto.getTicketId());
		ValidatorUtility.isNotNull(ticketData, ResponseCodeConstants.INVALID_REQUEST_CODE);
		//Aunj check
		List<PartnerSettlementRateDTO> settlementDto = Utility.getTicketData(ticketData, List.class);
		if (settlementDto == null) {
			log.error("No existing L1 agent request found for ticketId : {}", agentActionDto.getTicketId());
			return responseDTOBuilder.build(ResponseCodeConstants.NO_DATA_FOUND_CODE);
		}
		String url =  mwImtPaymentUrl + APIConstants.UPDATE + APIConstants.PARTNER_SETTLEMENT_RATE;
		RestTemplate restTemplate = new RestTemplate();
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
		HttpEntity<Object> entity = new HttpEntity<>(settlementDto, headers);
		log.info("");
		ResponseEntity<ResponseDTO> response = restTemplate.postForEntity(url, entity, ResponseDTO.class);
		ResponseDTO responseDTO = response.getBody();
		log.info("Response for update partner settlement rate : {}", responseDTO);
		return responseDTO;
	}

	@Override
	public String getAgentModule() {
		return "update_partner_settlement_rate";
	}

}
