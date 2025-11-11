package com.finnomo.mw.service.impl;

import java.util.*;

import javax.servlet.http.HttpServletRequest;

import com.finnomo.mw.dto.*;
import com.finnomo.mw.enums.Channel;
import com.finnomo.mw.enums.VendorCodeEnum;
import com.finnomo.mw.mw.repo.R2PPaymentLinkRepository;
import com.finnomo.mw.service.NotificationService;
import org.apache.commons.lang3.ObjectUtils;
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
import com.finnomo.mw.core.enums.TransactionAction;
import com.finnomo.mw.core.enums.TransactionStatus;
import com.finnomo.mw.core.enums.TransactionSubType;
import com.finnomo.mw.core.model.ReversalTransactionHistory;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.core.model.TransactionHistory;
import com.finnomo.mw.core.repo.ReversalTransactionHistoryRepository;
import com.finnomo.mw.core.repo.TransactionHistoryRepository;
import com.finnomo.mw.enums.TransactionType;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

import static com.finnomo.mw.constants.ApplicationConstants.CANCEL_TRANSACTON;
import static com.finnomo.mw.constants.ApplicationConstants.TRANSACTION_STATUS;
import static com.finnomo.mw.core.enums.TransactionStatus.SUCCESS;

@Service
@Slf4j
public class CompletionTicketRequest implements TicketRequest {

	@Value("${mw.imt.payment.url}")
	private String mwImtPaymentUrl;
	@Value("${mw.payment.url}")
	private String mwPaymentUrl;

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Autowired
	private TransactionHistoryRepository transactionHistoryRepository;

	@Autowired
	private UserValidationService userValidationService;

	@Autowired
	private ReversalTransactionHistoryRepository reversalTransactionHistoryRepository;

    @Autowired
    private NotificationService notificationService;

	@Autowired
	private PaymentService paymentService;

	@Autowired
	private R2PPaymentLinkRepository r2PPaymentLinkRepository;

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

		String api = APIConstants.REVERSAL + APIConstants.PENDING + APIConstants.TXN_COMPLETION;
		ReversalTransactionHistory revTransactionHistory = reversalTransactionHistoryRepository
				.findFirstByTransactionId(transactionIdDto.getTransactionId());

		ResponseDTO responseDTO = new ResponseDTO();
		int responseCode;
		Utility.setRequestId(request, transactionHistory.getRequestId());
		Utility.setCustomrId(request, transactionHistory.getCustomerId());
		transactionHistory.setTransactionStatusRemarks(agentActionDto.getApproveComment());
        Map<String,String> dataMap = new HashMap<>();

		if (ApplicationConstants.APPROVED_STATUS.equals(agentActionDto.getApproveStatus().toString())
				&& ApplicationConstants.APPROVED_STATUS
						.equals(agentActionDto.getAgentLevelData().getL1ApproveStatus())) {
			responseCode = ResponseCodeConstants.SUCCESS_CODE;
			// if (isDeregistered(request, transactionHistory)) {
			// responseDTO = paymentService.chargeBackInUnSettle(request,
			// transactionHistory, null, null);
			// }
			if (revTransactionHistory != null && TransactionType.REMITTANCE.equals(transactionHistory.getTransactionType())) {
				log.info("pending txn completion started for txnId: {} and txnType: {}, txnSubType : {}",
						transactionHistory.getTransactionId(), transactionHistory.getTransactionType(),
						transactionHistory.getTransactionSubType());
				String url = mwImtPaymentUrl + api;
				log.info("Url : {} to call another service.", url);

				TxnCompletionDTO txnCompletionDto = new TxnCompletionDTO();
				txnCompletionDto.setPayerTransactionHistory(transactionHistory);
				txnCompletionDto.setTxnStatus(TransactionStatus.SUCCESS);
				txnCompletionDto.setRemarks(agentActionDto.getApproveComment());
				txnCompletionDto.setTransactionId(transactionIdDto.getTransactionId());
                dataMap.put("type",transactionHistory.getTransactionType().name());
                dataMap.put("transactionId",transactionHistory.getTransactionId());
                dataMap.put("review_outcome",ApplicationConstants.EVENT_APPROVED_STATUS);
                notificationService.pushTransitionEvent(ApplicationConstants.MANUAL_TRANSACTION_REVIEW, null, null,transactionHistory.getCustomerId(), dataMap);
				dataMap.put(ApplicationConstants.SOURCE, ApplicationConstants.MANUAL);
				dataMap.put("failure_reason", TransactionStatus.SUCCESS.equals(transactionHistory.getTransactionStatus())?"NA":transactionHistory.getTransactionStatusRemarks());
				notificationService.pushTransitionEvent(ApplicationConstants.TRANSACTION_STATUS, null, transactionHistory,transactionHistory.getCustomerId(), dataMap);

				RestTemplate restTemplate = new RestTemplate();
				HttpHeaders headers = new HttpHeaders();
				headers.setContentType(MediaType.APPLICATION_JSON);
				headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
				HttpEntity<Object> entity = new HttpEntity<>(txnCompletionDto, headers);
				log.info("Reversal transaction completion started for SUCCESS from L1 & L2 on txnType : {} and RestCall : {}",
						transactionHistory.getTransactionType(), entity);
				ResponseEntity<ResponseDTO> response = restTemplate.postForEntity(url, entity, ResponseDTO.class);
				responseDTO = response.getBody();
				log.info("Response for txn completion : {}", responseDTO);
			} else {
				if (TransactionType.ADD_MONEY.equals(transactionHistory.getTransactionType())) {
					log.info("pending txn completion started for txnId: {} and txnType: {}",
							transactionHistory.getTransactionId(), transactionHistory.getTransactionType());
					String url = mwPaymentUrl + ApplicationConstants.ADD_MONEY + ApplicationConstants.COMPLETE;
					log.info("Url : {} to call another service.", url);

					TxnCompletionDTO txnCompletionDto = new TxnCompletionDTO();
					txnCompletionDto.setPayerTransactionHistory(transactionHistory);
					txnCompletionDto.setTxnStatus(TransactionStatus.SUCCESS);
					txnCompletionDto.setRemarks(agentActionDto.getApproveComment());
					txnCompletionDto.setTransactionId(transactionHistory.getTransactionId());

					RestTemplate restTemplate = new RestTemplate();
					HttpHeaders headers = new HttpHeaders();
					headers.setContentType(MediaType.APPLICATION_JSON);
					headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
					HttpEntity<Object> entity = new HttpEntity<>(txnCompletionDto, headers);
					log.info(
							"Transaction completion started for SUCCESS from L1 & L2 on txnType : {} and RestCall : {}",
							transactionHistory.getTransactionType(), entity);
					ResponseEntity<ResponseDTO> response = restTemplate.postForEntity(url, entity, ResponseDTO.class);
					responseDTO = response.getBody();
					log.info("Response for txn completion : {}", responseDTO);
				} else if (TransactionType.PEERTOPEER_INWARD_TRANSFER.equals(transactionHistory.getTransactionType())
						|| TransactionType.PEERTOMERCHANT_INWARD_TRANSFER
								.equals(transactionHistory.getTransactionType())) {
					log.info("pending inward txn completion started for txnId: {} and txnType: {}",
							transactionHistory.getTransactionId(), transactionHistory.getTransactionType());
					String url = mwPaymentUrl + ApplicationConstants.INWARD_TRANSACTION + ApplicationConstants.COMPLETE;
					log.info("Url : {} to call another service.", url);

					TxnCompletionDTO txnCompletionDto = new TxnCompletionDTO();
					txnCompletionDto.setPayerTransactionHistory(transactionHistory);
					txnCompletionDto.setTxnStatus(TransactionStatus.SUCCESS);
					txnCompletionDto.setRemarks(agentActionDto.getApproveComment());
					txnCompletionDto.setTransactionId(transactionHistory.getTransactionId());

					Map<String, String> reqHeaders = extractHeaders(request);
					RestTemplate restTemplate = new RestTemplate();
					HttpHeaders headers = new HttpHeaders();
					headers.setContentType(MediaType.APPLICATION_JSON);
					headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
					headers.add(ApplicationConstants.APP_LANG, reqHeaders.get(ApplicationConstants.APP_LANG));
					headers.add(ApplicationConstants.APP_NAME, reqHeaders.get(ApplicationConstants.APP_NAME));
					headers.add(ApplicationConstants.CHANNEL, reqHeaders.get(ApplicationConstants.CHANNEL));
					HttpEntity<Object> entity = new HttpEntity<>(txnCompletionDto, headers);
					log.info(
							"Transaction completion started for SUCCESS from L1 & L2 on txnType : {} and RestCall : {}",
							transactionHistory.getTransactionType(), entity);
					ResponseEntity<ResponseDTO> response = restTemplate.postForEntity(url, entity, ResponseDTO.class);
					responseDTO = response.getBody();
					log.info("Response for txn completion : {}", responseDTO);
				} else if (TransactionType.PEERTOBANK_TRANSFER.equals(transactionHistory.getTransactionType())
						|| TransactionType.PEERTOPEER_TRANSFER.equals(transactionHistory.getTransactionType())
						|| TransactionType.PEERTOMERCHANT_TRANSFER.equals(transactionHistory.getTransactionType())) {
					log.info("pending txn completion started for txnId: {} and txnType: {}",
							transactionHistory.getTransactionId(), transactionHistory.getTransactionType());
					String url = mwPaymentUrl + ApplicationConstants.TXN_COMPLETION;
					log.info("Url : {} to call another service.", url);

					TxnCompletionDTO txnCompletionDto = new TxnCompletionDTO();
					txnCompletionDto.setPayerTransactionHistory(transactionHistory);
					txnCompletionDto.setTxnStatus(TransactionStatus.SUCCESS);
					txnCompletionDto.setRemarks(agentActionDto.getApproveComment());
					txnCompletionDto.setTransactionId(transactionHistory.getTransactionId());

					dataMap.put("type", transactionHistory.getTransactionType().name());
					dataMap.put("transactionId", transactionHistory.getTransactionId());
					dataMap.put("review_outcome", ApplicationConstants.EVENT_APPROVED_STATUS);
					notificationService.pushTransitionEvent(ApplicationConstants.MANUAL_TRANSACTION_REVIEW, null, null,
							transactionHistory.getCustomerId(), dataMap);
					dataMap.put(ApplicationConstants.SOURCE, ApplicationConstants.MANUAL);
					dataMap.put("failure_reason", TransactionStatus.SUCCESS.equals(transactionHistory.getTransactionStatus()) ? "NA"
							: transactionHistory.getTransactionStatusRemarks());
					notificationService.pushTransitionEvent(ApplicationConstants.TRANSACTION_STATUS, null, transactionHistory,
							transactionHistory.getCustomerId(), dataMap);

					RestTemplate restTemplate = new RestTemplate();
					HttpHeaders headers = new HttpHeaders();
					headers.setContentType(MediaType.APPLICATION_JSON);
					headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
					HttpEntity<Object> entity = new HttpEntity<>(txnCompletionDto, headers);
					log.info(
							"Transaction completion started for SUCCESS from L1 & L2 on txnType : {} and RestCall : {}",
							transactionHistory.getTransactionType(), entity);
					ResponseEntity<ResponseDTO> response = restTemplate.postForEntity(url, entity, ResponseDTO.class);
					responseDTO = response.getBody();
					log.info("Response for txn completion : {}", responseDTO);
				} else if (TransactionType.UTILITY.equals(transactionHistory.getTransactionType())
						|| TransactionType.UTILITY_KAHRAMAA.equals(transactionHistory.getTransactionType())
						|| TransactionType.UTILITY_KARAWA.equals(transactionHistory.getTransactionType())) {
					log.info("pending txn completion started for txnId: {} and txnType: {}",
							transactionHistory.getTransactionId(), transactionHistory.getTransactionType());
					String url = mwPaymentUrl + ApplicationConstants.TXN_COMPLETION;
					log.info("Url : {} to call another service.", url);

					TxnCompletionDTO txnCompletionDto = new TxnCompletionDTO();
					txnCompletionDto.setPayerTransactionHistory(transactionHistory);
					txnCompletionDto.setTxnStatus(TransactionStatus.SUCCESS);
					txnCompletionDto.setRemarks(agentActionDto.getApproveComment());
					txnCompletionDto.setTransactionId(transactionHistory.getTransactionId());

					dataMap.put("type", transactionHistory.getTransactionType().name());
					dataMap.put("transactionId", transactionHistory.getTransactionId());
					dataMap.put("review_outcome", ApplicationConstants.EVENT_APPROVED_STATUS);
					notificationService.pushTransitionEvent(ApplicationConstants.MANUAL_TRANSACTION_REVIEW, null, null,
							transactionHistory.getCustomerId(), dataMap);
					dataMap.put(ApplicationConstants.SOURCE, ApplicationConstants.MANUAL);
					dataMap.put("failure_reason", TransactionStatus.SUCCESS.equals(transactionHistory.getTransactionStatus()) ? "NA"
							: transactionHistory.getTransactionStatusRemarks());
					notificationService.pushTransitionEvent(ApplicationConstants.TRANSACTION_STATUS, null, transactionHistory,
							transactionHistory.getCustomerId(), dataMap);

					RestTemplate restTemplate = new RestTemplate();
					HttpHeaders headers = new HttpHeaders();
					headers.setContentType(MediaType.APPLICATION_JSON);
					headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
					HttpEntity<Object> entity = new HttpEntity<>(txnCompletionDto, headers);
					log.info(
							"Transaction completion started for SUCCESS from L1 & L2 on txnType : {} and RestCall : {}",
							transactionHistory.getTransactionType(), entity);
					ResponseEntity<ResponseDTO> response = restTemplate.postForEntity(url, entity, ResponseDTO.class);
					responseDTO = response.getBody();
					log.info("Response for txn completion : {}", responseDTO);
				}
				else {
					log.info("pending txn completion started for txnId: {} and txnType: {}",
							transactionHistory.getTransactionId(), transactionHistory.getTransactionType());
					String url = mwPaymentUrl + ApplicationConstants.TXN_COMPLETION;
					log.info("Url : {} to call another service.", url);

					TxnCompletionDTO txnCompletionDto = new TxnCompletionDTO();
					txnCompletionDto.setPayerTransactionHistory(transactionHistory);
					txnCompletionDto.setTxnStatus(TransactionStatus.SUCCESS);
					txnCompletionDto.setRemarks(agentActionDto.getApproveComment());
					txnCompletionDto.setTransactionId(transactionHistory.getTransactionId());

                    dataMap.put("type",transactionHistory.getTransactionType().name());
                    dataMap.put("review_outcome",ApplicationConstants.EVENT_APPROVED_STATUS);
                    dataMap.put("transactionId",transactionHistory.getTransactionId());
                    notificationService.pushTransitionEvent(ApplicationConstants.MANUAL_TRANSACTION_REVIEW, null, null,transactionHistory.getCustomerId(), dataMap);
					dataMap.put(ApplicationConstants.SOURCE, ApplicationConstants.MANUAL);
					dataMap.put("failure_reason", TransactionStatus.SUCCESS.equals(transactionHistory.getTransactionStatus())?"NA":transactionHistory.getTransactionStatusRemarks());
               		notificationService.pushTransitionEvent(ApplicationConstants.TRANSACTION_STATUS, null, transactionHistory,transactionHistory.getCustomerId(), dataMap);
	

                    RestTemplate restTemplate = new RestTemplate();
					HttpHeaders headers = new HttpHeaders();
					headers.setContentType(MediaType.APPLICATION_JSON);
					headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
					HttpEntity<Object> entity = new HttpEntity<>(txnCompletionDto, headers);
					log.info(
							"Transaction completion started for SUCCESS from L1 & L2 on txnType : {} and RestCall : {}",
							transactionHistory.getTransactionType(), entity);
					ResponseEntity<ResponseDTO> response = restTemplate.postForEntity(url, entity, ResponseDTO.class);
					responseDTO = response.getBody();
					log.info("Response for txn completion : {}", responseDTO);
					if (responseDTO.getStatusCode() >= ResponseCodeConstants.SUCCESS_CODE) {
						log.info("Transaction completion successful for transactionId: {} with status: {}",
								transactionHistory.getTransactionId(), responseDTO.getStatusCode());
						if (TransactionType.REQUEST_MONEY.equals(transactionHistory.getTransactionType())) {
							//update final status of r2p link table based on transaction status --> SUCCESS
							updateTransactionStatusInR2PPaymentLinkTable(transactionHistory, TransactionStatus.SUCCESS, R2PRequestDto.Status.PAID);
						}
					}else{
						log.error("update to update r2p link table failed for transactionId: {} with status: {}",
								transactionHistory.getTransactionId(), responseDTO.getStatusCode());
					}
				}
			}
		} else if (ApplicationConstants.REJECTED_STATUS.equals(agentActionDto.getAgentLevelData().getL1ApproveStatus())
				&& ApplicationConstants.APPROVED_STATUS.equals(agentActionDto.getApproveStatus().toString())) {
			responseCode = ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY;
			if(Channel.QPAY.equals(transactionHistory.getChannel())){
				responseCode = ResponseCodeConstants.SUCCESS_CODE;
			}
			if (isDeregistered(request, transactionHistory)) {
				paymentService.chargeBackInUnSettle(request, transactionHistory, null, null);
				return responseDTOBuilder.build(responseCode);
			}
			log.info("transactionHistory object : {} ", transactionHistory);
			if (revTransactionHistory != null && TransactionType.REMITTANCE.equals(transactionHistory.getTransactionType())) {
				log.info("pending txn completion started for txnId: {} and txnType: {}, txnSubType : {}",
						transactionHistory.getTransactionId(), transactionHistory.getTransactionType(),
						transactionHistory.getTransactionSubType());
				String url = mwImtPaymentUrl + api;
				log.info("Url : {} to call another service.", url);

				TxnCompletionDTO txnCompletionDto = new TxnCompletionDTO();
				txnCompletionDto.setPayerTransactionHistory(transactionHistory);
				txnCompletionDto.setTxnStatus(TransactionStatus.FAILURE);
				txnCompletionDto.setRemarks(agentActionDto.getApproveComment());
				txnCompletionDto.setTransactionId(transactionIdDto.getTransactionId());
                dataMap.put("type",transactionHistory.getTransactionType().name());
                dataMap.put("review_outcome",ApplicationConstants.REJECTED_STATUS);
                dataMap.put("transactionId",transactionHistory.getTransactionId());
                notificationService.pushTransitionEvent(ApplicationConstants.MANUAL_TRANSACTION_REVIEW, null, null,transactionHistory.getCustomerId(), dataMap);
				dataMap.put(ApplicationConstants.SOURCE, ApplicationConstants.MANUAL);
				dataMap.put("failure_reason", TransactionStatus.SUCCESS.equals(transactionHistory.getTransactionStatus())?"NA":transactionHistory.getTransactionStatusRemarks());
               	notificationService.pushTransitionEvent(ApplicationConstants.TRANSACTION_STATUS, null, transactionHistory,transactionHistory.getCustomerId(), dataMap);

                RestTemplate restTemplate = new RestTemplate();
				HttpHeaders headers = new HttpHeaders();
				headers.setContentType(MediaType.APPLICATION_JSON);
				headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
				HttpEntity<Object> entity = new HttpEntity<>(txnCompletionDto, headers);
				log.info(
						"Reversal transaction completion started for FAILURE from L1 & L2 on txnType : {} and RestCall : {}",
						transactionHistory.getTransactionType(), entity);
				ResponseEntity<ResponseDTO> response = restTemplate.postForEntity(url, entity, ResponseDTO.class);
				responseDTO = response.getBody();
				log.info("Response for txn completion : {}", responseDTO);
			} else {
				if (TransactionType.ADD_MONEY.equals(transactionHistory.getTransactionType())) {
					log.info("pending txn completion started for txnId: {} and txnType: {}",
							transactionHistory.getTransactionId(), transactionHistory.getTransactionType());
					String url = mwPaymentUrl + ApplicationConstants.ADD_MONEY + ApplicationConstants.COMPLETE;
					log.info("Url : {} to call another service.", url);

					TxnCompletionDTO txnCompletionDto = new TxnCompletionDTO();
					txnCompletionDto.setPayerTransactionHistory(transactionHistory);
					txnCompletionDto.setTxnStatus(TransactionStatus.FAILURE);
					txnCompletionDto.setRemarks(agentActionDto.getApproveComment());
					txnCompletionDto.setTransactionId(transactionHistory.getTransactionId());

					RestTemplate restTemplate = new RestTemplate();
					HttpHeaders headers = new HttpHeaders();
					headers.setContentType(MediaType.APPLICATION_JSON);
					headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
					headers.add(ApplicationConstants.CORRELATION_ID, request.getHeader(ApplicationConstants.CORRELATION_ID));

					HttpEntity<Object> entity = new HttpEntity<>(txnCompletionDto, headers);
					log.info(
							"Transaction completion started for SUCCESS from L1 & L2 on txnType : {} and RestCall : {}",
							transactionHistory.getTransactionType(), entity);
					ResponseEntity<ResponseDTO> response;
					try {
						response = restTemplate.postForEntity(url, entity, ResponseDTO.class);
						responseDTO = response.getBody();
					}catch (Exception ex){
						log.error("Exception Occurred : {} : {}",ex,ex.getMessage());
						responseDTO = null;
					}
					log.info("Response for txn completion : {}", responseDTO);
				} else if (TransactionType.PEERTOBANK_TRANSFER.equals(transactionHistory.getTransactionType())
						|| TransactionType.PEERTOPEER_TRANSFER.equals(transactionHistory.getTransactionType())
						|| TransactionType.PEERTOMERCHANT_TRANSFER.equals(transactionHistory.getTransactionType())) {
					log.info("pending txn completion started for txnId: {} and txnType: {}",
							transactionHistory.getTransactionId(), transactionHistory.getTransactionType());

					String url = mwPaymentUrl + ApplicationConstants.TXN_COMPLETION;
					log.info("Url : {} to call another service.", url);

					RestTemplate restTemplate = new RestTemplate();
					HttpHeaders headers = new HttpHeaders();
					headers.setContentType(MediaType.APPLICATION_JSON);
					headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));

					log.info("Transaction Status {} ", transactionHistory.getTransactionStatus());
					
					dataMap.put("type", transactionHistory.getTransactionType().name());
					dataMap.put("review_outcome", ApplicationConstants.REJECTED_STATUS);
					dataMap.put("transactionId", transactionHistory.getTransactionId());

					notificationService.pushTransitionEvent(ApplicationConstants.MANUAL_TRANSACTION_REVIEW, null, null,
							transactionHistory.getCustomerId(), dataMap);

					TxnCompletionDTO txnCompletionDto = new TxnCompletionDTO();
					txnCompletionDto.setPayerTransactionHistory(transactionHistory);
					txnCompletionDto.setTxnStatus(TransactionStatus.FAILURE);
					txnCompletionDto.setRemarks(agentActionDto.getApproveComment());
					txnCompletionDto.setTransactionId(transactionHistory.getTransactionId());

					HttpEntity<Object> entity = new HttpEntity<>(txnCompletionDto, headers);

					log.info(
							"Transaction completion started for FAILURE from L1 & L2 on txnType : {} and RestCall : {}",
							transactionHistory.getTransactionType(), entity);
					ResponseEntity<ResponseDTO> response = restTemplate.postForEntity(url, entity, ResponseDTO.class);
					responseDTO = response.getBody();
					if(Channel.QPAY.equals(transactionHistory.getChannel())){
						responseCode = ObjectUtils.isEmpty(responseDTO)?responseCode:responseDTO.getStatusCode();
					}
					log.info("Response responseCode : {}", responseCode);
					log.info("Response for txn completion : {}", responseDTO);
					transactionHistory.setTransactionStatus(TransactionStatus.FAILURE);
					
					dataMap.put(ApplicationConstants.SOURCE, ApplicationConstants.MANUAL);
					dataMap.put("failure_reason", SUCCESS.equals(transactionHistory.getTransactionStatus()) ? "NA"
							: transactionHistory.getTransactionStatusRemarks());
					
					notificationService.pushTransitionEvent(TRANSACTION_STATUS, null, transactionHistory,
							transactionHistory.getCustomerId(), dataMap);
					log.info("Response for txn completion : {}", responseDTO);
				} else if (TransactionType.UTILITY.equals(transactionHistory.getTransactionType())
						|| TransactionType.UTILITY_KAHRAMAA.equals(transactionHistory.getTransactionType())
						|| TransactionType.UTILITY_KARAWA.equals(transactionHistory.getTransactionType())) {
					log.info("pending txn completion started for txnId: {} and txnType: {}",
							transactionHistory.getTransactionId(), transactionHistory.getTransactionType());

					String url = mwPaymentUrl + ApplicationConstants.TXN_COMPLETION;
					log.info("Url : {} to call another service.", url);

					RestTemplate restTemplate = new RestTemplate();
					HttpHeaders headers = new HttpHeaders();
					headers.setContentType(MediaType.APPLICATION_JSON);
					headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));

					log.info("Transaction Status {} ", transactionHistory.getTransactionStatus());
					
					dataMap.put("type", transactionHistory.getTransactionType().name());
					dataMap.put("review_outcome", ApplicationConstants.REJECTED_STATUS);
					dataMap.put("transactionId", transactionHistory.getTransactionId());

					notificationService.pushTransitionEvent(ApplicationConstants.MANUAL_TRANSACTION_REVIEW, null, null,
							transactionHistory.getCustomerId(), dataMap);

					TxnCompletionDTO txnCompletionDto = new TxnCompletionDTO();
					txnCompletionDto.setPayerTransactionHistory(transactionHistory);
					txnCompletionDto.setTxnStatus(TransactionStatus.FAILURE);
					txnCompletionDto.setRemarks(agentActionDto.getApproveComment());
					txnCompletionDto.setTransactionId(transactionHistory.getTransactionId());

					HttpEntity<Object> entity = new HttpEntity<>(txnCompletionDto, headers);

					log.info(
							"Transaction completion started for FAILURE from L1 & L2 on txnType : {} and RestCall : {}",
							transactionHistory.getTransactionType(), entity);
					ResponseEntity<ResponseDTO> response = restTemplate.postForEntity(url, entity, ResponseDTO.class);
					responseDTO = response.getBody();
					if(Channel.QPAY.equals(transactionHistory.getChannel())){
						responseCode = ObjectUtils.isEmpty(responseDTO)?responseCode:responseDTO.getStatusCode();
					}
					log.info("Response responseCode : {}", responseCode);
					log.info("Response for txn completion : {}", responseDTO);
					transactionHistory.setTransactionStatus(TransactionStatus.FAILURE);
					
					dataMap.put(ApplicationConstants.SOURCE, ApplicationConstants.MANUAL);
					dataMap.put("failure_reason", SUCCESS.equals(transactionHistory.getTransactionStatus()) ? "NA"
							: transactionHistory.getTransactionStatusRemarks());
					
					notificationService.pushTransitionEvent(TRANSACTION_STATUS, null, transactionHistory,
							transactionHistory.getCustomerId(), dataMap);
					log.info("Response for txn completion : {}", responseDTO);
				} else {
					log.info("pending txn completion started for txnId: {} and txnType: {}",
							transactionHistory.getTransactionId(), transactionHistory.getTransactionType());

					String url = "";

					RestTemplate restTemplate = new RestTemplate();
					HttpHeaders headers = new HttpHeaders();
					headers.setContentType(MediaType.APPLICATION_JSON);
					headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));

					log.info("Transaction Status {} ", transactionHistory.getTransactionStatus());
					
					dataMap.put("type",transactionHistory.getTransactionType().name());
                    dataMap.put("review_outcome",ApplicationConstants.REJECTED_STATUS);
					dataMap.put("transactionId", transactionHistory.getTransactionId());

					notificationService.pushTransitionEvent(ApplicationConstants.MANUAL_TRANSACTION_REVIEW, null, null,
							transactionHistory.getCustomerId(), dataMap);
					
					if (transactionHistory.getTransactionStatus().name().equals(TransactionStatus.PENDING.name())
							&& ValidatorUtility.isNotNullAndEmpty(transactionHistory.getNar4ReferenceNum())
							&& transactionHistory.getNar4ReferenceNum().equalsIgnoreCase(VendorCodeEnum.TP.name())) {
						url = mwImtPaymentUrl + CANCEL_TRANSACTON;
						IMTCancelTransDTO imtCancelTransDTO = IMTCancelTransDTO.builder()
								.txnId(transactionHistory.getTransactionId())
								.otherSystemTxnId(transactionHistory.getReferenceNum())
								.vendorCode(transactionHistory.getNar4ReferenceNum())
								.reason(agentActionDto.getApproveComment()).build();

                        HttpEntity<Object> entity = new HttpEntity<>(imtCancelTransDTO, headers);
						log.info("Transaction cancellation started for Vendor : {} and RestCall : {}", transactionHistory.getNar4ReferenceNum(), entity);
						ResponseEntity<ResponseDTO> response = restTemplate.postForEntity(url, entity, ResponseDTO.class);
						responseDTO = response.getBody();
						if (responseDTO == null || responseDTO.getStatusCode() < ResponseCodeConstants.SUCCESS_CODE) {
							log.error("Error while performing action for ticket id : {}", agentActionDto.getTicketId());
							return responseDTO;
						}
					}
					url = mwPaymentUrl + ApplicationConstants.TXN_COMPLETION;
					log.info("Url : {} to call another service.", url);

					TxnCompletionDTO txnCompletionDto = new TxnCompletionDTO();
					txnCompletionDto.setPayerTransactionHistory(transactionHistory);
					txnCompletionDto.setTxnStatus(TransactionStatus.FAILURE);
					txnCompletionDto.setRemarks(agentActionDto.getApproveComment());
					txnCompletionDto.setTransactionId(transactionHistory.getTransactionId());

					HttpEntity<Object> entity = new HttpEntity<>(txnCompletionDto, headers);

					log.info(
							"Transaction completion started for SUCCESS from L1 & L2 on txnType : {} and RestCall : {}",
							transactionHistory.getTransactionType(), entity);
					ResponseEntity<ResponseDTO> response = restTemplate.postForEntity(url, entity, ResponseDTO.class);
					responseDTO = response.getBody();
					if(Channel.QPAY.equals(transactionHistory.getChannel())){
						responseCode = ObjectUtils.isEmpty(responseDTO)?responseCode:responseDTO.getStatusCode();
					}
					log.info("Response responseCode : {}", responseCode);
					log.info("Response for txn completion : {}", responseDTO);
					log.info("Response for txn completion : {}", responseDTO.getData());
					transactionHistory.setTransactionStatus(TransactionStatus.FAILURE);
					
					
					dataMap.put(ApplicationConstants.SOURCE, ApplicationConstants.MANUAL);
					dataMap.put("failure_reason", SUCCESS.equals(transactionHistory.getTransactionStatus()) ? "NA"
							: transactionHistory.getTransactionStatusRemarks());
					
					notificationService.pushTransitionEvent(TRANSACTION_STATUS, null, transactionHistory,
							transactionHistory.getCustomerId(), dataMap);
					log.info("Response for txn completion : {}", responseDTO);


					if (responseDTO.getStatusCode() >= ResponseCodeConstants.SUCCESS_CODE) {
						if(TransactionType.REQUEST_MONEY.equals(transactionHistory.getTransactionType())){
							log.info("Transaction completion successful for transactionId: {} with status: {}",
									transactionHistory.getTransactionId(), responseDTO.getStatusCode());
							updateTransactionStatusInR2PPaymentLinkTable(transactionHistory, TransactionStatus.FAILURE, R2PRequestDto.Status.PENDING);
						}
					}else{
						log.error("update to update r2p link table failed for transactionId: {} with status: {}",
								transactionHistory.getTransactionId(), responseDTO.getStatusCode());
					}

				}
			}
		} else if ((ApplicationConstants.REJECTED_STATUS.equals(agentActionDto.getAgentLevelData().getL1ApproveStatus())
				&& ApplicationConstants.REJECTED_STATUS.equals(agentActionDto.getApproveStatus().toString()))
				|| ApplicationConstants.APPROVED_STATUS.equals(agentActionDto.getAgentLevelData().getL1ApproveStatus())
						&& ApplicationConstants.REJECTED_STATUS.equals(agentActionDto.getApproveStatus().toString())) {
			log.info("No Transaction Completion action to be taken for L1 : {} and L2 : {}. PENDING",
					agentActionDto.getAgentLevelData().getL1ApproveStatus(), agentActionDto.getApproveComment());
			transactionHistory.setTransactionStatusRemarks(agentActionDto.getApproveComment());
			transactionHistory.setTicketNum("");
			transactionHistory = transactionHistoryRepository.save(transactionHistory);
            if(TransactionType.REMITTANCE.equals(transactionHistory.getTransactionType())
					|| TransactionType.PEERTOBANK_TRANSFER.equals(transactionHistory.getTransactionType())
					|| TransactionType.PEERTOPEER_TRANSFER.equals(transactionHistory.getTransactionType())
					|| TransactionType.PEERTOMERCHANT_TRANSFER.equals(transactionHistory.getTransactionType())
					|| TransactionType.UTILITY.equals(transactionHistory.getTransactionType())
					|| TransactionType.UTILITY_KAHRAMAA.equals(transactionHistory.getTransactionType())
					|| TransactionType.UTILITY_KARAWA.equals(transactionHistory.getTransactionType())){
                dataMap.put("type",transactionHistory.getTransactionType().name());
                dataMap.put("review_outcome",ApplicationConstants.PENDING_STATUS);
                dataMap.put("transactionId",transactionHistory.getTransactionId());
                notificationService.pushTransitionEvent(ApplicationConstants.MANUAL_TRANSACTION_REVIEW, null, null,transactionHistory.getCustomerId(), dataMap);
				dataMap.put(ApplicationConstants.SOURCE, ApplicationConstants.MANUAL);
				dataMap.put("failure_reason", TransactionStatus.SUCCESS.equals(transactionHistory.getTransactionStatus())?"NA":transactionHistory.getTransactionStatusRemarks());
               	notificationService.pushTransitionEvent(ApplicationConstants.TRANSACTION_STATUS, null, transactionHistory,transactionHistory.getCustomerId(), dataMap);

			}
			responseCode = ResponseCodeConstants.SUCCESS_CODE;
			responseDTO.setData(transactionHistory); // same txn update with transactionStatusRemark = L1 & l2 approve
														// comment.
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
		} else {
			log.info("approvedStatus is neither Success not Failure");
			return responseDTOBuilder.build(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}
		if (responseDTO == null || responseDTO.getStatusCode() < ResponseCodeConstants.SUCCESS_CODE) {
			return responseDTO;
		}
		log.info("Transaction responseDTO for L1 && L2 action for pending txn: {}", responseDTO.getData());
		return responseDTOBuilder.build(responseCode);
	}

	@SuppressWarnings("unused")
	private boolean isDeregistered(HttpServletRequest request, TransactionHistory transactionHistory) {
		try {
			UserValidationDto userValidationDto = UserValidationDto.builder()
					.identifier(String.valueOf(transactionHistory.getCustomerId()))
					.actualAmount(transactionHistory.getTransactionAmount())
					.totalAmount(transactionHistory.getTransactionTotalAmount())
					.txnType(transactionHistory.getTransactionType()).txnAction(TransactionAction.CREDIT).build();
			if (TransactionType.REMITTANCE.equals(transactionHistory.getTransactionType()))
				userValidationDto.setVendorCode(transactionHistory.getNar4ReferenceNum());
			if (TransactionType.UTILITY.equals(transactionHistory.getTransactionType()))
				userValidationDto
						.setTxnType(TransactionSubType.KAHRAMAA.equals(transactionHistory.getTransactionSubType())
								? TransactionType.UTILITY_KAHRAMAA
								: TransactionType.valueOf(transactionHistory.getTransactionSubType().name()));
			ResponseDTO responseDTO = userValidationService.userValidation(request, userValidationDto);
			log.info("Response from user validation for deregistered check: {}", responseDTO);
			if (responseDTO.getStatusCode().equals(ResponseCodeConstants.NO_CUSTOMER_PROFILE_FOUND_CODE))
				return true;
		} catch (Exception e) {
			log.error("Error in isDeregistered: {}, {}", e.getMessage(), ExceptionUtils.getStackTrace(e));
		}
		return false;
	}
	
	 public Map<String, String> extractHeaders(HttpServletRequest request) {
	        Enumeration<String> headerNames = request.getHeaderNames();
	        if (headerNames == null) {
	            return Collections.emptyMap();
	        }

	        Map<String, String> headersMap = new java.util.HashMap<>();
	        while (headerNames.hasMoreElements()) {
	            String headerName = headerNames.nextElement();
	            String headerValue = request.getHeader(headerName);
	            headersMap.put(headerName, headerValue);
	        }

	        return headersMap;
	    }

	@Override
	public String getAgentModule() {
		return "change_status_for_pending_transaction";
	}

	private void updateTransactionStatusInR2PPaymentLinkTable(TransactionHistory transactionHistory,
															  TransactionStatus failure,
															  R2PRequestDto.Status status) {
		R2PRequestDto r2PRequestDto = new R2PRequestDto();
		r2PRequestDto.setTxnId(transactionHistory.getTransactionId());
		r2PRequestDto.setTransactionType(transactionHistory.getTransactionType().name());
		r2PRequestDto.setTransactionStatus(failure.name());
		r2PRequestDto.setStatus(status);
		r2PPaymentLinkRepository.updatePaymentStatus(r2PRequestDto);
	}
}
