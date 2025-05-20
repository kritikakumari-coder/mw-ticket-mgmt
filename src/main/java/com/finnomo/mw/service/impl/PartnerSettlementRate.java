package com.finnomo.mw.service.impl;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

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

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.IMTVendorUsdRateDTO;
import com.finnomo.mw.dto.PartnerSettlementRateDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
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
	
	@Autowired
	private ObjectMapper mapper;
	
	@Value("${mw.imt.payment.url}")
	private String mwImtPaymentUrl;
	
	private final String URL = "/imt/settlement-rate/create";
	

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		try {
			log.info("Taking action on ticket id : {}", agentActionDto.getTicketId());
			if (!ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
				log.info("status is not success, so returning back");
				return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
			}
			String ticketData = One97PayWalletWebEncription.decrypt(agentActionDto.getTicket().getTicketData());
			log.info("Successfully decoded ticket data for ticket id : {}", agentActionDto.getTicketId());
			ValidatorUtility.isNotNull(ticketData, ResponseCodeConstants.INVALID_REQUEST_CODE);

			Map<String, List<IMTVendorUsdRateDTO>> reversedMap = mapper.readValue(ticketData,
					new TypeReference<Map<String, List<IMTVendorUsdRateDTO>>>() {
					});

			List<IMTVendorUsdRateDTO> oldList = reversedMap.get("OLD");
			List<IMTVendorUsdRateDTO> newList = reversedMap.get("NEW");
			log.info("oldList : {} ", oldList);
			log.info("newList : {} ", newList);
			
			PartnerSettlementRateDTO settlementDto = PartnerSettlementRateDTO.builder().usdRateDTO(newList)
					.ticketId(String.valueOf(agentActionDto.getTicket().getTicketId()))
					.agentLevelDataId(agentActionDto.getTicket().getAgentLevelDataId()).build();

			log.info("settlement dto values : {}", settlementDto);
			String url = mwImtPaymentUrl + URL;
			RestTemplate restTemplate = new RestTemplate();
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
			headers.set("agentId", Utility.getAgentId(request));
			headers.set("channel", Utility.getChannel(request).name());
			HttpEntity<Object> entity = new HttpEntity<>(settlementDto, headers);
			log.info("calling imt service");
			ResponseEntity<ResponseDTO> response = restTemplate.postForEntity(url, entity, ResponseDTO.class);
			log.info("response received from imt : {}", response);
			ResponseDTO responseDTO = response.getBody();
			log.info("Response for update partner settlement rate : {}", responseDTO);
			return responseDTO;
		} catch (Exception e) {
			log.error("Error occured while performing action on partner settlement ticket : {}",
					ExceptionUtils.getStackTrace(e));
			return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
		}
	}

	@Override
	public String getAgentModule() {
		return "PARTNER_SETTLEMENT_RATE";
	}

}
