package com.finnomo.mw.service.impl;

import java.util.Arrays;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.enums.TransactionAction;
import com.finnomo.mw.core.enums.TransactionStatus;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.core.model.TransactionHistory;
import com.finnomo.mw.core.repo.CustomerWalletRepository;
import com.finnomo.mw.core.repo.TransactionHistoryRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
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
	
	@Value("${mw.imt.payment.url}")
	private String mwImtPaymentUrl;

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Autowired
	private TransactionHistoryRepository transactionHistoryRepository;

	@Autowired
	private PaymentService paymentService;

	@Autowired
	private UserValidationService userValidationService;
	
	@Autowired
	private CustomerWalletRepository customerWalletRepo;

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

		ResponseDTO responseDTO = new ResponseDTO();
		int responseCode;
		Utility.setRequestId(request, transactionHistory.getRequestId());
		Utility.setCustomrId(request, transactionHistory.getCustomerId());
		transactionHistory.setTransactionStatusRemarks(agentActionDto.getApproveComment());

		TransactionHistory payeeTransactionHistory = buildInternalTxnHistory(transactionHistory);
//		payeeTransactionHistory.setDeviceLocation(request.getHeader(ApplicationConstants.DEVICE_LOCATION));
		
		if (ApplicationConstants.APPROVED_STATUS.equals(agentActionDto.getApproveStatus().toString())
				&& ApplicationConstants.APPROVED_STATUS.equals(agentActionDto.getAgentLevelData().getL1ApproveStatus())) {
			responseCode = ResponseCodeConstants.SUCCESS_CODE;
			if (TransactionType.PEERTOPEER_TRANSFER.equals(transactionHistory.getTransactionType())
					|| TransactionType.PEER_TO_MERCHANT.equals(transactionHistory.getTransactionType())
					|| TransactionType.DIGITAL_PAYMENT.equals(transactionHistory.getTransactionType())
					|| TransactionType.DOMESTIC_TRANSFER.equals(transactionHistory.getTransactionType())
					|| TransactionType.PEERTOPEER_OUTWARD_TRANSFER.equals(transactionHistory.getTransactionType())
					|| TransactionType.PEERTOMERCHANT_OUTWARD_TRANSFER.equals(transactionHistory.getTransactionType())
					|| TransactionType.P2P_NONREG.equals(transactionHistory.getTransactionType())) {
				log.info("Transaction completion started for SUCCESS from L1 & L2 on txnType : {}",
						transactionHistory.getTransactionType());
				responseDTO = paymentService.completePaymentSuccess(request, transactionHistory, payeeTransactionHistory, null);
				log.info("Response for txn completion : {}", responseDTO);
			}
			else if(TransactionType.REMITTANCE.equals(transactionHistory.getTransactionType())) {
				log.info("REMITTANCE type pending txn completion started for txnId: {}", transactionHistory.getTransactionId());
				
				String url = mwImtPaymentUrl + ApplicationConstants.IMT_TXN_PENDING_TICKET_COMPLETION;
				RestTemplate restTemplate = new RestTemplate();
				HttpHeaders headers = new HttpHeaders();
				headers.setContentType(MediaType.APPLICATION_JSON);
				headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
				HttpEntity<Object> entity = new HttpEntity<>(transactionHistory, headers);
				log.info("Transaction completion started for SUCCESS from L1 & L2 on txnType : {} and RestCall : {}",
						transactionHistory.getTransactionType(), entity);
				ResponseEntity<ResponseDTO> response = restTemplate.postForEntity(url, entity, ResponseDTO.class);
				responseDTO = response.getBody();
				log.info("Response for txn completion : {}", responseDTO);
			} else {
				log.info("Transaction type at this ticketId : {} is not valid request to APPROVE txn.", ticket.getTicketId());
				return responseDTOBuilder.build(ResponseCodeConstants.INVALID_REQUEST_CODE);
			}
			
		} 
		else if (ApplicationConstants.REJECTED_STATUS.equals(agentActionDto.getAgentLevelData().getL1ApproveStatus())
				&& ApplicationConstants.APPROVED_STATUS.equals(agentActionDto.getApproveStatus().toString())) {
			responseCode = ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY;
			if (isDeregistered(request, transactionHistory)) {
				responseDTO = paymentService.chargeBackInUnSettle(request, transactionHistory, null, null);
			} 
			else if (TransactionType.PEERTOPEER_TRANSFER.equals(transactionHistory.getTransactionType())
					|| TransactionType.PEER_TO_MERCHANT.equals(transactionHistory.getTransactionType())
					|| TransactionType.DIGITAL_PAYMENT.equals(transactionHistory.getTransactionType())
					|| TransactionType.DOMESTIC_TRANSFER.equals(transactionHistory.getTransactionType())
					|| TransactionType.PEERTOPEER_OUTWARD_TRANSFER.equals(transactionHistory.getTransactionType())
					|| TransactionType.PEERTOMERCHANT_OUTWARD_TRANSFER.equals(transactionHistory.getTransactionType())
					|| TransactionType.P2P_NONREG.equals(transactionHistory.getTransactionType())) {
				log.info("Transaction completion started for REJECTED from L1 & L2 on txnType : {}",
						transactionHistory.getTransactionType());
				responseDTO = paymentService.chargeBack(request, transactionHistory, payeeTransactionHistory, null);
			} else if(TransactionType.REMITTANCE.equals(transactionHistory.getTransactionType())) {
				
				transactionHistory.setTransactionStatus(TransactionStatus.FAILURE);
				log.info("REMITTANCE pending txn Failure started for txnId: {} at ticketId : {}", transactionHistory.getTransactionId(), ticket.getTicketId());
				
				String url = mwImtPaymentUrl + ApplicationConstants.IMT_TXN_PENDING_TICKET_COMPLETION;
				RestTemplate restTemplate = new RestTemplate();
				HttpHeaders headers = new HttpHeaders();
				headers.setContentType(MediaType.APPLICATION_JSON);
				headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
				HttpEntity<Object> entity = new HttpEntity<>(transactionHistory, headers);
				log.info("Transaction completion started for REJECTED from L1 & L2 on txnType : {} and RestCall : {}",
						transactionHistory.getTransactionType(), entity);
				ResponseEntity<ResponseDTO> response = restTemplate.postForEntity(url, entity, ResponseDTO.class);
				responseDTO = response.getBody();
				log.info("Response for txn completion : {}", responseDTO);
			} else {
				log.info("Transaction type at this ticketId : {} is not valid request to REJECT txn.", ticket.getTicketId());
				return responseDTOBuilder.build(ResponseCodeConstants.INVALID_REQUEST_CODE);
			}
		} 
		else if ((ApplicationConstants.REJECTED_STATUS.equals(agentActionDto.getAgentLevelData().getL1ApproveStatus())
				&& ApplicationConstants.REJECTED_STATUS.equals(agentActionDto.getApproveStatus().toString()))
				|| ApplicationConstants.APPROVED_STATUS.equals(agentActionDto.getAgentLevelData().getL1ApproveStatus())
						&& ApplicationConstants.REJECTED_STATUS.equals(agentActionDto.getApproveStatus().toString())) {
			log.info("No Transaction Completion action to be taken for L1 : {} and L2 : {}. PENDING",
					agentActionDto.getAgentLevelData().getL1ApproveStatus(), agentActionDto.getApproveComment());
			transactionHistory.setTransactionStatusRemarks("L1: " + agentActionDto.getAgentLevelData().getL1ApproveStatus() +" && L2: "+ agentActionDto.getApproveComment());
			transactionHistory = transactionHistoryRepository.save(transactionHistory);
			responseCode = ResponseCodeConstants.SUCCESS_CODE;
			responseDTO.setData(transactionHistory); // same txn update with transactionStatusRemark = L1 & l2 approve comment.
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
		}
		else {
			log.info("approvedStatus is neither Success not Failure");
			return responseDTOBuilder.build(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}
		if(responseDTO == null || responseDTO.getStatusCode() < ResponseCodeConstants.SUCCESS_CODE) {
			return responseDTO;
		}
		log.info("Transaction responseDTO for L1 && L2 action for pending txn: {}", responseDTO.getData());
		return responseDTOBuilder.build(responseCode);
	}

	private TransactionHistory buildInternalTxnHistory(TransactionHistory transactionHistory) {
		
		log.info("Inside buildInternalTxnHistory for Pending txn Completion.");
		
		if(TransactionType.REMITTANCE.equals(transactionHistory.getTransactionType())) {
			return null;
		}
		
		double customerClosingBalance = customerWalletRepo.findByCustomerId(transactionHistory.getPayeeCustomerId()).getBalance();
		
		TransactionHistory payeeTransactionHistory = new TransactionHistory();
		
		BeanUtils.copyProperties(transactionHistory, payeeTransactionHistory);
		payeeTransactionHistory.setCustomerClosingBalance(customerClosingBalance);
		payeeTransactionHistory.setTransactionAction(TransactionAction.CREDIT);
		payeeTransactionHistory.setCustomerId(transactionHistory.getPayeeCustomerId());
		
		return payeeTransactionHistory;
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
