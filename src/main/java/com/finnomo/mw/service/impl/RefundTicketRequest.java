package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import com.finnomo.mw.core.model.ReversalTransactionHistory;
import com.finnomo.mw.core.repo.ReversalTransactionHistoryRepository;
import com.finnomo.mw.enums.Channel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.enums.TransactionStatus;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.Ticket;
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
import org.springframework.util.ObjectUtils;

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
	PaymentService paymentService;

	@Autowired
	ReversalTransactionHistoryRepository reversalTransactionHistoryRepository;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {

		log.info("Taking action on ticket id : {} and agentActionDto : {}", agentActionDto.getTicketId(),agentActionDto);
		ReversalDto reversalDto = null;
		Ticket ticket = agentActionDto.getTicket();

		if (!ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			try {
				log.info("inside RefundTicketRequest ");
				reversalDto = Utility.getObjectFromTicketData(ticket.getTicketData(), ReversalDto.class);
				log.info("reversalDto : {} ", reversalDto);
				if (ObjectUtils.isEmpty(reversalDto)) {
					log.info("status is not success, so returning back");
					return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
				}
				ReversalTransactionHistory reversalTransactionHistory =
						reversalTransactionHistoryRepository.findFirstByReversalTransactionId(reversalDto.getTransactionId());
				if (ObjectUtils.isEmpty(reversalTransactionHistory) || !Channel.QPAY.equals(reversalTransactionHistory.getChannel())) {
					return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
				}
				log.info("reversalTransactionHistory : {} ", reversalTransactionHistory);
				reversalDto.setTransactionType(reversalTransactionHistory.getTransactionType());
				reversalDto.setTransactionId(reversalTransactionHistory.getParentTransactionId());
			} catch (Exception ex) {
				log.error("exception in : RefundTicketRequest : {}", ex.getMessage());
				return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
			}
		}

		if(ObjectUtils.isEmpty(reversalDto)) {
			log.info("inside RefundTicketRequest ");
			reversalDto = Utility.getObjectFromTicketData(ticket.getTicketData(), ReversalDto.class);
			log.info("reversalDto : {} ", reversalDto);
		}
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

		if(ObjectUtils.isEmpty(reversalDto.getTransactionType())) {
			log.info("v1 reversalDto : {}", reversalDto);
			ReversalTransactionHistory reversalTransactionHistory = reversalTransactionHistoryRepository.findFirstByReversalTransactionId(reversalDto.getTransactionId());
			log.info("v2 reversalTransactionHistory : {}", reversalTransactionHistory);
			if (!ObjectUtils.isEmpty(reversalTransactionHistory)) {
				reversalDto.setTransactionType(reversalTransactionHistory.getTransactionType());
				reversalDto.setTransactionId(reversalTransactionHistory.getParentTransactionId());
				log.info("v3 reversalDto post fetch reversal txn : {}", reversalDto);
			} else {
				return responseDTOBuilder.build(ResponseCodeConstants.FAILURE_CODE);
			}
		}
		switch (reversalDto.getTransactionType()) {
		case REMITTANCE:
			try {
				responseDTO = imtPaymentReversalService.reversalTxn(request, reversalDto);

				if(responseDTO.getStatusCode()==ResponseCodeConstants.REVERSAL_TXN_PENDING_PARKED){
					log.info("Pending Park transaction Case : {}", responseDTO);
					responseDTO =  responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
				}

			} catch (Exception e) {
				log.error("exception in : IMT reversalTxn : {}", e.getMessage());
			}
			break;
		case PEER_TO_MERCHANT_REVERSAL:
		case PEER_TO_MERCHANT:
			log.info("doing p2m reversal with reversalDTO : {}",reversalDto);
			try {
				responseDTO = paymentService.reversalTxn(request, reversalDto);
				if(!ObjectUtils.isEmpty(responseDTO)
						&& ResponseCodeConstants.TRANSACTION_REJECTED == responseDTO.getStatusCode()) {
					log.info("TRANSACTION_REJECTED Successfully from Payments Service {}", responseDTO);
					return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
				}
			}catch (Exception ex){
				log.error("exception in : PEER_TO_MERCHANT_REVERSAL reversalTxn : {}", ex.getMessage());
			}
			break;

		case MERCHANT_TO_BANK:	
		case PEERTOBANK_TRANSFER:
			log.info("doing p2b/M2B reversal");
			try {
				responseDTO = bankPaymentReversalService.reversalTxn(request, reversalDto);
			} catch (Exception e) {
				log.error("exception in : PEERTOBANK reversalTxn : {}", e.getMessage());
			}
			break;

			default:
				break;
		}

		log.info("Response from reversalTxn : {}", responseDTO);
		return responseDTO;
	}

	@Override
	public String getAgentModule() {
		return "reverse_transaction";
	}

}
