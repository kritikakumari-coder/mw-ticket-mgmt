package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.AllocateIbanRequestDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CustIbanTicketRequest implements TicketRequest {

	private final WebClientUtility webClientUtility;

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	CustIbanTicketRequest(WebClientUtility webClientUtility) {
		this.webClientUtility = webClientUtility;
	}

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {

		try {
			if (!(ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())
					|| ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus()))) {
				log.info("approvedStatus is neither Success not Failure");
				throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
			}

			Ticket ticket = agentActionDto.getTicket();
			AllocateIbanRequestDTO allocateIbanRequestDTO = Utility.getObjectFromTicketData(ticket.getTicketData(),
					AllocateIbanRequestDTO.class);
			ValidatorUtility.isNotNull(allocateIbanRequestDTO, ResponseCodeConstants.NO_DATA_FOUND_CODE);
			if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {
				ResponseDTO responseDTO = webClientUtility
						.updateVibanAllocationStatus(allocateIbanRequestDTO.getCustomerId(), "REJECTED");
				log.info("responseDTO : {}", responseDTO);
				log.info("txnId : {}", allocateIbanRequestDTO.getTxnId());

				if (responseDTO.getStatusCode() != ResponseCodeConstants.SUCCESS_CODE
						|| StringUtils.isEmpty(allocateIbanRequestDTO.getTxnId())) {
					log.info("could not update viban allocation status : {}", responseDTO);
					return responseDTO;
				}
				log.info("viban allocation status updated to REJECTED successfully");
				// call payment to complete transation as failure

				allocateIbanRequestDTO.setStatusCode(ResponseCodeConstants.FAILURE_CODE);
				responseDTO = webClientUtility.completeTransaction(request, allocateIbanRequestDTO);
				return responseDTO;
			}
			allocateIbanRequestDTO.setIsTicketApproved(true);
			log.info("allocateIbanRequestDTO : {}", allocateIbanRequestDTO);
			ResponseDTO allocateIbanResponse = webClientUtility.allocateIban(allocateIbanRequestDTO);
			if (allocateIbanResponse.getStatusCode() != ResponseCodeConstants.IBAN_ALLOCATED_SUCCESS) {
				log.info("could not allocate iban : {}", allocateIbanResponse);
				return allocateIbanResponse;
			}
			log.info("iban allocated successfully, going to complete the transaction.");
			log.info("txnId : {}", allocateIbanRequestDTO.getTxnId());
			if(StringUtils.isEmpty(allocateIbanRequestDTO.getTxnId()))
			{
				log.info("txnId is empty, no need to complete the transaction.");
				return allocateIbanResponse;
			}
			allocateIbanRequestDTO.setStatusCode(ResponseCodeConstants.SUCCESS_CODE);
			ResponseDTO completeTransactionResponse = webClientUtility.completeTransaction(request,
					allocateIbanRequestDTO);
			if (completeTransactionResponse.getStatusCode() == ResponseCodeConstants.SUCCESS_CODE) {
				return allocateIbanResponse;
			}
			return completeTransactionResponse;

		} catch (Exception e) {
			log.error("Exception occurred in takeAction of CustIbanTicketRequest : {}",
					ExceptionUtils.getStackTrace(e));
			return responseDTOBuilder.build(ResponseCodeConstants.FAILURE_CODE);
		}
	}

	@Override
	public String getAgentModule() {
		return "CUST_IBAN_ALLOCATION";
	}
}
