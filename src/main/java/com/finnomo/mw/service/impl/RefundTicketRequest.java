package com.finnomo.mw.service.impl;

import java.util.HashMap;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.enums.TransactionStatus;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.core.repo.TransactionHistoryRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.ReversalDto;
import com.finnomo.mw.service.BankPaymentReversalService;
import com.finnomo.mw.service.IMTPaymentReversalService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.DateUtility;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class RefundTicketRequest implements TicketRequest {

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Autowired
	private BankPaymentReversalService bankPaymentReversalService;
	
	@Autowired
	private IMTPaymentReversalService imtPaymentReversalService;

	@Autowired
	private TransactionHistoryRepository transactionHistoryRepository;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {

		log.info("Taking action on ticket id : {}", agentActionDto.getTicketId());
		if (!ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			log.info("status is not success, so returning back");
			return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
		}
		
		Ticket ticket = agentActionDto.getTicket();
		
		log.info("insisde RefundTicketRequest ");
		ReversalDto reversalDto = Utility.getObjectFromTicketData(ticket.getTicketData(), ReversalDto.class);
		log.info("reversalDto : {} ",reversalDto );
		ValidatorUtility.isNotNull(reversalDto, ResponseCodeConstants.NO_DATA_FOUND_CODE);

		AgentDetail agentDetail = agentActionDto.getAgentDetail();
		reversalDto.setL2AgentId(String.valueOf(agentDetail.getAgentDetailId()));
		reversalDto.setL2AgentName(agentDetail.getAgentName());
		reversalDto.setL2ApproveComment(agentActionDto.getApproveComment());
		reversalDto.setL2ApproveStatus(agentActionDto.getApproveStatus().name());
		reversalDto.setL2ApproveDateTime(DateUtility.getCurrentTimeStamp());
		reversalDto.setTxnStatus(TransactionStatus.valueOf(agentActionDto.getApproveStatus().name()));
		if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus()))
			reversalDto.setTxnStatus(TransactionStatus.SUCCESS);
		else
			reversalDto.setTxnStatus(TransactionStatus.FAILURE);

		ResponseDTO responseDTO = responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
		log.info("reversalDto final  : {} ",reversalDto );
		switch (reversalDto.getTransactionType()) {
		case REMITTANCE:
			try {
				responseDTO = imtPaymentReversalService.reversalTxn(request, reversalDto);
			} catch (Exception e) {
				log.error("exception in : IMT reversalTxn : {}", e.getMessage());
			}
			break;
		case PEERTOBANK_TRANSFER:
			log.info("doing p2b reversal");
			try {
				responseDTO = bankPaymentReversalService.reversalTxn(request, reversalDto);
			} catch (Exception e) {
				log.error("exception in : PEERTOBANK reversalTxn : {}", e.getMessage());
			}
			break;

			default:
				break;
		}

		if (responseDTO != null && responseDTO.getStatusCode() == ResponseCodeConstants.SUCCESS_CODE) {
			HashMap<String, Object> hm = new HashMap<String, Object>();
			hm.put("transactionStatus", reversalDto.getTxnStatus());
			hm.put("creditStatus", reversalDto.getTxnStatus());

			transactionHistoryRepository.update(reversalDto.getTransactionId(), hm);
		}
		log.info("Response from reversalTxn : {}", responseDTO);
		return responseDTO;
	}

	@Override
	public String getAgentModule() {
		return "reverse_transaction";
	}

}
