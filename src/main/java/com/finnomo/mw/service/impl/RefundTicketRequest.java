package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.enums.TransactionStatus;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.ReversalTransactionHistory;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.core.repo.ReversalTransactionHistoryRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.ReversalDto;
import com.finnomo.mw.enums.TransactionType;
import com.finnomo.mw.service.BankPaymentReversalService;
import com.finnomo.mw.service.IMTPaymentReversalService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.DateUtility;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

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

    @Autowired
    NotificationService notificationService;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {

		log.info("Taking action on ticket id : {} and agentActionDto : {}", agentActionDto.getTicketId(),agentActionDto);

		if (!ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			Ticket ticket = agentActionDto.getTicket();
			log.info("inside RefundTicketRequest ");
			ReversalDto reversalDto = Utility.getObjectFromTicketData(ticket.getTicketData(), ReversalDto.class);
			log.info("reversalDto : {} ",reversalDto );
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

		if(ObjectUtils.isEmpty(reversalDto.getTransactionType())) {
			ReversalTransactionHistory reversalTransactionHistory = reversalTransactionHistoryRepository.findFirstByReversalTransactionId(reversalDto.getTransactionId());
			if (!ObjectUtils.isEmpty(reversalTransactionHistory)) {
				reversalDto.setTransactionType(reversalTransactionHistory.getTransactionType());
				reversalDto.setTransactionId(reversalTransactionHistory.getParentTransactionId());
				log.info("reversalDto post fetch reversal txn : {}", reversalDto);
			} else {
				return responseDTOBuilder.build(ResponseCodeConstants.FAILURE_CODE);
			}
		}
        Map<String,String> dataMap = new HashMap<>();
		switch (reversalDto.getTransactionType()) {
		case REMITTANCE:
			try {
				responseDTO = imtPaymentReversalService.reversalTxn(request, reversalDto);

				if(responseDTO.getStatusCode()==ResponseCodeConstants.REVERSAL_TXN_PENDING_PARKED){
					log.info("Pending Park transaction Case : {}", responseDTO);
					responseDTO =  responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
				}
                dataMap.put("type",reversalDto.getTransactionType().name());
                dataMap.put("review_outcome", agentActionDto.getApproveStatus().name());
                dataMap.put("transactionId",reversalDto.getTransactionId());
                notificationService.pushTransitionEvent(ApplicationConstants.MANUAL_TRANSACTION_REVIEW, null, null,Utility.getCustomerId(request), dataMap);


            } catch (Exception e) {
				log.error("exception in : IMT reversalTxn : {}", e.getMessage());
			}
			break;
		case PEER_TO_MERCHANT_REVERSAL:
		case PEER_TO_MERCHANT:	
			log.info("doing p2m reversal with reversalDTO : {}", reversalDto);
			try {
				responseDTO = paymentService.reversalTxn(request, reversalDto);
			} catch (Exception ex) {
				log.error("exception in : PEER_TO_MERCHANT_REVERSAL reversalTxn : {}", ex.getMessage());
			} finally {
				// Trigger Refund_Status event for PEER_TO_MERCHANT (both success and failure cases)
				if (TransactionType.PEER_TO_MERCHANT.equals(reversalDto.getTransactionType()) 
						|| TransactionType.PEER_TO_MERCHANT_REVERSAL.equals(reversalDto.getTransactionType())) {
					triggerRefundStatusEvent(request, reversalDto, responseDTO, "P2M");
				}
			}
			break;

		case UTILITY:
		case FEE:
		case SALARY_DISBURSEMENT:
		case CASHBACK:
			log.info("doing {} reversal with reversalDTO : {}", reversalDto.getTransactionType(), reversalDto);
			try {
				responseDTO = paymentService.reversalTxn(request, reversalDto);
				log.info("response from payment's reversalTxn : {}", responseDTO);
				if (responseDTO != null
						&& responseDTO.getStatusCode().equals(ResponseCodeConstants.USER_VALIDATION_VELOCITY_FAILURE)) {
					log.info("Validation/Velocity failure case : {}", responseDTO);
					responseDTO = responseDTOBuilder.build(ResponseCodeConstants.USER_VALIDATION_VELOCITY_FAILURE);
					if (TransactionType.SALARY_DISBURSEMENT.equals(reversalDto.getTransactionType()) || TransactionType.CASHBACK.equals(reversalDto.getTransactionType())) {
						log.info("velocity failure case for {}", reversalDto.getTransactionType());
						responseDTO.setStatusCode(ResponseCodeConstants.USER_VALIDATION_VELOCITY_FAILURE_ERRORCODE);
						log.info("responseDTO after status code modification for {}: {}", reversalDto.getTransactionType(),
								responseDTO);
					}
				}
			} catch (Exception ex) {
				log.error("exception in : {} reversalTxn : {}", reversalDto.getTransactionType(), ex.getMessage());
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

	/**
	 * Triggers Refund_Status event for P2M and P2B transactions
	 * This method is called in finally block to ensure event is triggered for both success and failure cases
	 * 
	 * @param request The HTTP servlet request containing headers
	 * @param reversalDto The reversal DTO containing transaction information
	 * @param responseDTO The response from the reversal transaction service
	 * @param transactionTypeLabel The transaction type label ("P2M" or "P2B")
	 */
	private void triggerRefundStatusEvent(HttpServletRequest request, ReversalDto reversalDto, ResponseDTO responseDTO, String transactionTypeLabel) {
		try {
			ReversalTransactionHistory reversalTransactionHistory = reversalTransactionHistoryRepository
					.findFirstByReversalTransactionId(reversalDto.getTransactionId());
			
			if (reversalTransactionHistory == null) {
				// Try to find by parent transaction ID if reversal transaction ID doesn't match
				reversalTransactionHistory = reversalTransactionHistoryRepository
						.findFirstByTransactionId(reversalDto.getTransactionId());
			}
			
			if (reversalTransactionHistory != null) {
				Long customerId = reversalTransactionHistory.getCustomerId();
				if (customerId != null) {
					// Determine status based on responseDTO and transaction status
					String status;
					String failureReason = "NA";
					
					// Check transaction status first for Pending case
					if (reversalTransactionHistory.getTransactionStatus() != null 
							&& TransactionStatus.PENDING.equals(reversalTransactionHistory.getTransactionStatus())) {
						status = "Pending";
					} else if (responseDTO != null && responseDTO.getStatusCode() != null 
							&& responseDTO.getStatusCode() >= ResponseCodeConstants.SUCCESS_CODE) {
						status = "Success";
					} else {
						status = "Failure";
						if (responseDTO != null && responseDTO.getMessage() != null) {
							failureReason = responseDTO.getMessage();
						} else if (reversalTransactionHistory.getTransactionStatusRemarks() != null) {
							failureReason = reversalTransactionHistory.getTransactionStatusRemarks();
						}
					}
					
					// Build dataMap with required attributes
					Map<String, String> refundStatusDataMap = new HashMap<>();
					if (request != null) {
						refundStatusDataMap.put(ApplicationConstants.CHANNEL, 
								request.getHeader(ApplicationConstants.CHANNEL) != null ? request.getHeader(ApplicationConstants.CHANNEL) : "");
						refundStatusDataMap.put(ApplicationConstants.APP_VERSION, 
								request.getHeader("appversion") != null ? request.getHeader("appversion") : "");
						refundStatusDataMap.put(ApplicationConstants.DEVICE_TYPE, 
								request.getHeader(ApplicationConstants.DEVICE_TYPE) != null ? request.getHeader(ApplicationConstants.DEVICE_TYPE) : "");
						refundStatusDataMap.put(ApplicationConstants.CUSTOMER_ID, 
								request.getHeader(ApplicationConstants.CUSTOMER_ID) != null ? request.getHeader(ApplicationConstants.CUSTOMER_ID) : String.valueOf(customerId));
						refundStatusDataMap.put(ApplicationConstants.DEVICE_ID, 
								request.getHeader(ApplicationConstants.DEVICE_ID) != null ? request.getHeader(ApplicationConstants.DEVICE_ID) : "");
					}

					refundStatusDataMap.put("Status", status);
					refundStatusDataMap.put("amount", 
							reversalTransactionHistory.getTransactionAmount() != null 
							? String.valueOf(reversalTransactionHistory.getTransactionAmount()) 
							: "0");
					refundStatusDataMap.put("type", transactionTypeLabel);
					refundStatusDataMap.put("failure_reason", failureReason);
					
					log.info("Triggering Refund_Status event for {} with dataMap: {}", transactionTypeLabel, refundStatusDataMap);
					notificationService.pushTransitionEvent(ApplicationConstants.Refund_Status, null, null, 
							customerId, refundStatusDataMap);
					log.info("Refund_Status event triggered successfully for customerId: {} and type: {}", customerId, transactionTypeLabel);
				} else {
					log.warn("Customer ID is null for reversal transaction: {}", reversalDto.getTransactionId());
				}
			} else {
				log.warn("ReversalTransactionHistory not found for transactionId: {}", reversalDto.getTransactionId());
			}
		} catch (Exception e) {
			log.error("Error triggering Refund_Status event for {}: {}", transactionTypeLabel, e.getMessage(), e);
		}
	}

	@Override
	public String getAgentModule() {
		return "reverse_transaction";
	}

}
