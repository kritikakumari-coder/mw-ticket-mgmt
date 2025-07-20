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
import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.enums.TransactionStatus;
import com.finnomo.mw.core.model.TransactionHistory;
import com.finnomo.mw.core.repo.TransactionHistoryRepository;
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
	
	@Autowired
	TransactionHistoryRepository transactionHistoryRepository;
	
	@Value("${bank.payment.url}")
	String bankPaymentUrl;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {

		try {
			Long ticketId=agentActionDto.getTicketId();
			log.info("inside take action for ticketId : {}",ticketId);
			TransactionHistory txnHistory=transactionHistoryRepository.findFirstByTicketId(ticketId.toString());
			log.info("txnHistory : {}",txnHistory);
			if(txnHistory==null)
			{
				log.info("no txn history found for ticketId : {}",ticketId);
				return responseDTOBuilder.build(ResponseCodeConstants.FAILURE_CODE);
			}

			if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus()))
			{
				log.info("ticket is approved, going to call bank payment for further action.");
				RestTemplate restTemplate = new RestTemplate();
				HttpHeaders headers = new HttpHeaders();
				headers.setContentType(MediaType.APPLICATION_JSON);
				headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
				headers.add("Channel", "WEB");
				HttpEntity<Object> entity = new HttpEntity<>(txnHistory, headers);
				ResponseEntity<ResponseDTO> atnResolutionResponseEntity = restTemplate
						.postForEntity(bankPaymentUrl + APIConstants.API_WEB_VERSIONING
								+ APIConstants.ATN_RESOLUTION, entity, ResponseDTO.class);
				log.info("response from bank payment : {}", atnResolutionResponseEntity);
			}
			else if(ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus()))
			{
				log.info("ticket is rejected, marking transaction as failed and closing the ticket.");
				txnHistory.setCreditStatus(TransactionStatus.FAILURE);
				txnHistory.setTransactionStatus(TransactionStatus.FAILURE);
				log.info("saving txnHistory with failed status : {}",txnHistory);
				transactionHistoryRepository.save(txnHistory);
				log.info("saved txnHistory with failed status.");
			}
			return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
		} catch (Exception e) {
			log.info("exception in atnresolution : {}", ExceptionUtils.getStackTrace(e));
			return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
		}
	}

	@Override
	public String getAgentModule() {
		return "ADD_MONEY_CONDITION_RESOLUTION";
	}

}
