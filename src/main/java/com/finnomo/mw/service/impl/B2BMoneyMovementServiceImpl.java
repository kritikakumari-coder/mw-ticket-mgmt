package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.finnomo.mw.constants.APIConstants;
import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.service.TicketRequest;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class B2BMoneyMovementServiceImpl implements TicketRequest {

	@Autowired
	ResponseDTOBuilder responseDTOBuilder;
	@Value("${payment.url}")
	String mwPaymentUrl;
	@Autowired
	private WebClient webClient;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {

		log.info("Taking action on ticket id : {}", agentActionDto.getTicketId());
		if (!ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			log.info("status is not success, so returning back");
			return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
		}
		String mwTicketUrl = mwPaymentUrl + APIConstants.API_VERSIONING + CoreConstants.VF_ORGANIZATION_M2M;

		ResponseDTO responseEntity = null;
		try {
			log.info("Executing url :{} ", mwTicketUrl);
			responseEntity = webClient.post().uri(mwTicketUrl)
					.header(ApplicationConstants.CHANNEL, ApplicationConstants.WEB)
					.bodyValue(agentActionDto.getTicket()).exchange().flatMap(response -> {
						return response.bodyToMono(ResponseDTO.class);
					}).block();
		} catch (Exception e) {
			log.error("Error fetching data from core-payment", e);
			responseEntity.setStatusCode(ResponseCodeConstants.EXCEPTION_CODE);
		}
		log.info("response from Core : {} ", responseEntity);
		return responseEntity;

	}

	@Override
	public String getAgentModule() {
		return "b2b_transfer";
	}

}
