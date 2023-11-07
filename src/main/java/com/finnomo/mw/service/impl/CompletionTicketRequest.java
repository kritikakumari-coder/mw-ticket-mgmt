package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.enums.TransactionAction;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.core.model.TransactionHistory;
import com.finnomo.mw.core.repo.TransactionHistoryRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.CompleteTransactionHistoryDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.TransactionIdDto;
import com.finnomo.mw.dto.UserValidationDto;
import com.finnomo.mw.enums.TransactionType;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CompletionTicketRequest implements TicketRequest {

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Autowired
	private TransactionHistoryRepository transactionHistoryRepository;

	@Autowired
	private PaymentService paymentService;

	@Autowired
	private UserValidationService userValidationService;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		Ticket ticket = agentActionDto.getTicket();
		TransactionIdDto transactionIdDto = Utility.getObjectFromTicketData(ticket.getTicketData(),
				TransactionIdDto.class);
		ValidatorUtility.isNotNull(transactionIdDto, ResponseCodeConstants.INVALID_REQUEST_CODE);
		log.info("transactionIdDto Found for ticketId: {}", ticket.getTicketId());

		TransactionHistory transactionHistory = transactionHistoryRepository
				.findFirstByTransactionId(transactionIdDto.getTransactionId());
		ValidatorUtility.isNotNull(transactionHistory, ResponseCodeConstants.NO_DATA_FOUND_CODE);
		log.info("TransactionHistory Found for transactionId: {}", transactionHistory.getTransactionId());

		ResponseDTO responseDTO;
		int responseCode;
		Utility.setRequestId(request, transactionHistory.getRequestId());
		Utility.setCustomrId(request, transactionHistory.getCustomerId());
		transactionHistory.setTransactionStatusRemarks(agentActionDto.getApproveComment());

		if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			responseCode = ResponseCodeConstants.SUCCESS_CODE;
			responseDTO = paymentService.completePaymentSuccess(request, transactionHistory, null, null);
			
		} else if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {
			responseCode = ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY;
			if (isDeregistered(request, transactionHistory)) {
				responseDTO = paymentService.chargeBackInUnSettle(request, transactionHistory, null, null);
			} else
				responseDTO = paymentService.chargeBack(request, transactionHistory, null, null);
		} else {
			log.info("approvedStatus is neither Success not Failure");
			throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}
		CompleteTransactionHistoryDTO completeTransactionHistoryDTO = (CompleteTransactionHistoryDTO) responseDTO
				.getData();
		transactionHistory = completeTransactionHistoryDTO.getPayerTransactionHistory();

		return responseDTOBuilder.build(responseCode, transactionHistory.buildTransactionHistoryDataObject());
	}

	private boolean isDeregistered(HttpServletRequest request, TransactionHistory transactionHistory) {
		try {
			UserValidationDto userValidationDto = UserValidationDto.builder()
					.identifier(String.valueOf(transactionHistory.getCustomerId()))
					.actualAmount(transactionHistory.getTransactionAmount())
					.totalAmount(transactionHistory.getTransactionTotalAmount())
					.txnType(transactionHistory.getTransactionType()).txnAction(TransactionAction.CREDIT).build();
			if (TransactionType.REMITTANCE.equals(transactionHistory.getTransactionType()))
				userValidationDto.setVendorCode(transactionHistory.getNar4ReferenceNum());
			ResponseDTO responseDTO = userValidationService.userValidation(request, userValidationDto);
			if (responseDTO.getStatusCode().equals(ResponseCodeConstants.NO_CUSTOMER_PROFILE_FOUND_CODE))
				return true;
		} catch (Exception e) {
			log.error("Error in isDeregistered: {}, {}", e.getMessage(), ExceptionUtils.getStackTrace(e));
		}
		return false;
	}

	@Override
	public String getAgentModule() {
		return "change_status_for_pending_transaction";
	}

}
