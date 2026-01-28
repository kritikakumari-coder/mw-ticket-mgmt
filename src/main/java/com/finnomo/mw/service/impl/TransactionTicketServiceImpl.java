package com.finnomo.mw.service.impl;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import com.finnomo.mw.core.enums.TransactionAction;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.EngagementConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.enums.SettlementStatus;
import com.finnomo.mw.core.enums.TransactionStatus;
import com.finnomo.mw.core.enums.TransactionSubStatus;
import com.finnomo.mw.core.enums.TransactionSubType;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.AgentDetail.AgentLevel;
import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.ReversalTransactionHistory;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.core.model.TransactionHistory;
import com.finnomo.mw.core.repo.AgentDetailRepository;
import com.finnomo.mw.core.repo.AgentLevelDataRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.core.repo.ReversalTransactionHistoryRepository;
import com.finnomo.mw.core.repo.TransactionHistoryRepository;
import com.finnomo.mw.dto.AgentAccessDetailMasterData;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.AtmTxnDisputeDTO;
import com.finnomo.mw.dto.InitiateTransactionReversalDTO;
import com.finnomo.mw.dto.MerchantTransferDTO;
import com.finnomo.mw.dto.QueueDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.ReversalDto;
import com.finnomo.mw.dto.SaveTicketResponse;
import com.finnomo.mw.dto.TransactionIdDto;
import com.finnomo.mw.enums.BORequestType;
import com.finnomo.mw.enums.ClickAction;
import com.finnomo.mw.enums.TransactionType;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.factory.AgentTypeFactory;
import com.finnomo.mw.factory.TicketRequestFactory;
import com.finnomo.mw.model.AgentAccessRights;
import com.finnomo.mw.mw.repo.AgentAccessRightsRepository;
import com.finnomo.mw.service.CoreTicketService;
import com.finnomo.mw.service.NotificationService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.service.TransactionTicketService;
import com.finnomo.mw.service.UpdateTicketService;
import com.finnomo.mw.service.UserBasedMessageService;
import com.finnomo.mw.utility.AmountUtility;
import com.finnomo.mw.utility.DateUtility;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

/**
 * @author sagar.kalra
 */

@Service
@Slf4j
public class TransactionTicketServiceImpl implements TransactionTicketService {

	@Value("${p2p.inward.reversal.time.threshold}")
	private Long p2pInwardreversalTimeThreshold;

    @Value("${salary.disbursement.reversal.time.threshold}")
    private Integer salaryDisbursementreversalTimeThreshold;

	@Value("${salary.disbursement.reversal.time.threshold}")
	private Integer cashbackReversalTimeThreshold;

	@Value("${reversal.ge.applicable.time.threshold}")
	private Long geTxnreversalTimeThreshold;

	@Value("${reversal.cb.applicable.time.threshold}")
	private Long cbTxnreversalTimeThreshold;

	@Value("${brand.name}")
	private String brandName;

	@Value("${call.center.help.details}")
	private String customerCareHelp;

	@Value("${sms.call.center.help.details}")
	private String smscustomerCareHelp;

	@Value("${fund.transfer.reversal.time}")
	private Integer fundTransferReversalTime;

	@Value("${kahramaa.reversal.time}")
	private  Integer kahramaaReversalTime;

	@Value("${qatar.cool.reversal.time}")
	private  Integer qatarCoolReversalTime;

	@Value("${karawa.reversal.time}")
	private  Integer karawaReversalTime;

	@Value("${prepaid.reversal.time}")
	private  Integer prepaidReversalTime;

	@Value("${postpaid.reversal.time}")
	private  Integer  postpaidReversalTime;

	@Autowired
	private TransactionHistoryRepository transactionHistoryRepository;
	@Autowired
	private UserBasedMessageService userMessageService;
	@Autowired
	private ReversalTransactionHistoryRepository reversalTransactionHistoryRepository;
	@Autowired
	private NotificationService notificationService;
	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Autowired
	private AgentAccessRightsRepository agentAccessRightsRepository;

	@Autowired
	private AgentDetailRepository agentDetailRepository;

	@Autowired
	private TicketRequestFactory ticketRequestFactory;

	@Autowired
	private AgentLevelDataRepository agentLevelDataRepository;

	@Autowired
	private CoreTicketService coreTicketService;

	@Autowired
	private ReversalTxnHistoryService reversalTxnHistoryService;

	@Autowired
	private CustomerProfileRepository customerProfileRepository;

	@Autowired
	UpdateTicketService updateTicketService;

	@Autowired
	private Producer producer;

	@Override
	public ResponseDTO createATMRefundTicket(HttpServletRequest request, AtmTxnDisputeDTO atmTxnDisputeDTO) {
		try {
			log.info("Entered create Refund ticket for ATM");
			TransactionHistory transactionHistory = transactionHistoryRepository
					.findFirstByTransactionId(atmTxnDisputeDTO.getTransactionId());
			ValidatorUtility.isNotNull(transactionHistory, ResponseCodeConstants.NO_TXN_FOUND);
			atmTxnDisputeDTO.setTransactionType(transactionHistory.getTransactionType());
			if (!transactionHistory.getTransactionType().equals(TransactionType.ATM_CASHIN)
					&& !transactionHistory.getTransactionType().equals(TransactionType.ATM_CASHOUT)) {
				return responseDTOBuilder.build(ResponseCodeConstants.INVALID_REQUEST_CODE);
			}

			if(TransactionStatus.PENDING.equals(transactionHistory.getTransactionStatus())){
				return responseDTOBuilder.build(ResponseCodeConstants.PENDING_TXN);
			}
			ReversalTransactionHistory reversalTxnHistory = reversalTransactionHistoryRepository
					.findFirstByParentTxnId(transactionHistory.getTransactionId());
			if (reversalTxnHistory != null
					&& TransactionStatus.PENDING.equals(reversalTxnHistory.getTransactionStatus())) {
				throw new ValidationException(ResponseCodeConstants.TXN_ALREADY_EXIST_FOR_REVERSAL);
			}

			if (reversalTxnHistory != null
					&& TransactionStatus.SUCCESS.equals(reversalTxnHistory.getTransactionStatus())) {
				throw new ValidationException(ResponseCodeConstants.REVERSAL_ALREADY_DONE);
			}
			log.info("Reversal Request validated successfully for txnId: {}", atmTxnDisputeDTO.getTransactionId());
			BORequestType requestType = null;
			if (TransactionType.ATM_CASHIN.equals(transactionHistory.getTransactionType())) {
				requestType = BORequestType.CASHIN_ATM;
			} else if (TransactionType.ATM_CASHOUT.equals(transactionHistory.getTransactionType())) {
				requestType = BORequestType.CASHOUT_ATM;
			}

			TicketRequest ticketRequest = ticketRequestFactory.getInstance(requestType);
			log.info("Ticket request: {}", ticketRequest);
			ValidatorUtility.isNotNull(ticketRequest, ResponseCodeConstants.INVALID_TICKET_CATEGORY);
			AgentDetail agentDetail = getAgentDetail(request, ticketRequest);
			log.info("creating atm revertransactionHistory ");

			ReversalTransactionHistory revTxnHistory = reversalTxnHistoryService.buildReversalTxnHistory(request,
					transactionHistory);

			AgentLevelData agentLevelData = AgentLevelData.builder().module(requestType)
					.customerId(transactionHistory.getCustomerId()).recordId(transactionHistory.getTransactionId())
					.build();
			agentLevelData.setL1AgentId(String.valueOf(agentDetail.getAgentDetailId()));
			agentLevelData.setL1AgentName(agentDetail.getAgentName());
			agentLevelData.setL1ApproveComment(ApplicationConstants.AUTO_APPROVED);
			agentLevelData.setL1ApproveReason(ApplicationConstants.AUTO_APPROVED);
			agentLevelData.setL1ApproveStatus(ApprovalStatus.SUCCESS.name());
			agentLevelData.setL1ApproveDateTime(DateUtility.getCurrentTimeStamp());
			agentLevelData.setCustomerId(transactionHistory.getCustomerId());
			Ticket ticket = new Ticket();
			ticket.setTicketCategory(requestType.name());
			ticket.setCustomerId(String.valueOf(transactionHistory.getCustomerId()));
			ticket.setRequesterUserType(ApplicationConstants.MAKER.toUpperCase());
			ticket.setRequestDescription(atmTxnDisputeDTO.getReversalReason());
			ticket.setRequestSubject(ApplicationConstants.TRANSACTIONS);
			ticket.setTicketData(Utility.getString(atmTxnDisputeDTO));
			ticket.setL1Status(ApplicationConstants.APPROVED_STATUS);
			ticket.setL2Status(ApplicationConstants.PENDING_STATUS);
			ticket.setOrderId(transactionHistory.getTransactionId());
			revTxnHistory.setChannel(Utility.getChannel(request));
			revTxnHistory.setTransactionAmount(0.0);
			revTxnHistory.setTransactionFee(0.0);
			revTxnHistory.setVodafoneComission(0.0);
			revTxnHistory.setVendorComission(0.0);
			revTxnHistory.setReversalWithCommission(false);
			revTxnHistory.setVendorSettlementStatus(SettlementStatus.PENDING);
			revTxnHistory.setTransactionStatus(TransactionStatus.PENDING);
			revTxnHistory.setL1AgentId(agentDetail.getAgentDetailId().toString());
			revTxnHistory.setL1AgentName(agentDetail.getAgentName());
			revTxnHistory.setL1ApproveComment(atmTxnDisputeDTO.getComment());
			revTxnHistory.setL1ApproveDateTime(Timestamp.valueOf(LocalDateTime.now()));
			revTxnHistory.setNar7ReferenceNum(atmTxnDisputeDTO.getRefundType().name());
			revTxnHistory.setReversalReason(atmTxnDisputeDTO.getActionType());

			agentLevelData = agentLevelDataRepository.save(agentLevelData);
			log.info("agentLevelData saved successfully: {}", agentLevelData);
			ticket.setAgentLevelDataId(String.valueOf(agentLevelData.getAgentLevelId()));
			SaveTicketResponse saveTicketResponse = coreTicketService.saveTicket(ticket);
			ValidatorUtility.isNotNull(saveTicketResponse, ResponseCodeConstants.EXCEPTION_CODE);

			log.info("Refund Ticket saved successfully: {}", saveTicketResponse);

			revTxnHistory.setTicketId(String.valueOf(saveTicketResponse.getTicketId()));

			reversalTransactionHistoryRepository.saveReversalTransactionHistory(revTxnHistory);
			transactionHistory.setTransactionSubStatus(TransactionSubStatus.DISPUTED);
			transactionHistory.setTicketNum(String.valueOf(saveTicketResponse.getTicketId()));
			transactionHistory.setNar5ReferenceNum(atmTxnDisputeDTO.getRefundType().name());
			transactionHistoryRepository.save(transactionHistory);

			customerCommunications(Utility.getRequestId(request), ClickAction.ATM_DISPUTE_INITIATE.name(),
					EngagementConstants.ATM_DISPUTE_INITIATE, revTxnHistory);

			return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE, saveTicketResponse);
		} catch (Exception e) {
			return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
		}
	}

	private void customerCommunications(Long requestId, String notificationCode, String engagementCode,
			ReversalTransactionHistory revTxnHistory) {
		Map<String, Object> map = new HashMap<>();

		log.info(ApplicationConstants.LOG_PREFIX + " , sending notification for {}", null, requestId,
				revTxnHistory.getCustomerId(), notificationCode);

		CustomerProfile profile = customerProfileRepository.findByCustomerId(revTxnHistory.getCustomerId());

		map.put(EngagementConstants.CUST_NAME, profile.getFirstName());
		map.put(EngagementConstants.MOBILE, profile.getMobile());
		map.put(EngagementConstants.CC_DETAILS, customerCareHelp);
		map.put(EngagementConstants.TICKET_NUM, revTxnHistory.getTicketId());
		map.put(EngagementConstants.AMOUNT, String.valueOf(revTxnHistory.getTransactionAmount()));
		map.put(EngagementConstants.TXN_NAME, userMessageService.getUserTxnType(revTxnHistory.getTransactionType()));

		if (Boolean.TRUE.equals(profile.getIsEmailVerified()))
			notificationService.sendTransactionNotification(revTxnHistory.getTransactionId(), profile.getCustomerId(),
					engagementCode, map);
		else
			notificationService.sendSms(revTxnHistory.getTransactionId(), profile.getCustomerId(), engagementCode, map);

		notificationService.sendInAppNotification(profile.getCustomerId(), notificationCode, map,
				revTxnHistory.getTransactionType().name());

		log.info(ApplicationConstants.LOG_PREFIX + " , notification sent for {}", null, requestId,
				revTxnHistory.getCustomerId(), notificationCode);

	}

	@Override
	public ResponseDTO createRefundTicket(HttpServletRequest request, ReversalDto reversalDto) {

		TransactionHistory transactionHistory = null;
		if (BORequestType.SALARY_REVERSAL.equals(reversalDto.getTicketCategory())){
			transactionHistory = transactionHistoryRepository
					.findFirstByTransactionIdAndTransactionAction(reversalDto.getTransactionId(),
							TransactionAction.DEBIT);
		} else {
			transactionHistory = transactionHistoryRepository
					.findFirstByTransactionId(reversalDto.getTransactionId());
		}

		
		ValidatorUtility.isNotNull(transactionHistory, ResponseCodeConstants.NO_TXN_FOUND);
		reversalDto.setTransactionType(transactionHistory.getTransactionType());
		
		log.info("transactionHistory found for Refund ticket creation is: {}", transactionHistory);

		ReversalTransactionHistory reversalTxnHistory = reversalTransactionHistoryRepository
				.findFirstByParentTxnId(transactionHistory.getTransactionId());

		if (reversalTxnHistory != null && TransactionStatus.PENDING.equals(reversalTxnHistory.getTransactionStatus())) {
			throw new ValidationException(ResponseCodeConstants.TXN_ALREADY_EXIST_FOR_REVERSAL);
		}

		if (reversalTxnHistory != null && TransactionStatus.SUCCESS.equals(reversalTxnHistory.getTransactionStatus())) {
			throw new ValidationException(ResponseCodeConstants.REVERSAL_ALREADY_DONE);
		}

		validateTransactionHistory(transactionHistory);
		log.info("Reversal Request validated successfully for txnId: {}", reversalDto.getTransactionId());

		BORequestType requestType = reversalDto.getTicketCategory() == null ? BORequestType.REFUND
				: reversalDto.getTicketCategory();

        if (requestType == null) {
            requestType = BORequestType.REFUND;
        }
        TicketRequest ticketRequest = ticketRequestFactory.getInstance(requestType);
        ValidatorUtility.isNotNull(ticketRequest, ResponseCodeConstants.INVALID_TICKET_CATEGORY);

		AgentAccessDetailMasterData agentAccessMasterData = getAgentAccessDetail(request, ticketRequest);

		AgentDetail agentDetail = agentAccessMasterData.getAgentDetails();
		AgentAccessRights agentAccessRights = agentAccessMasterData.getAgentAccessRights();
		log.info("creating revertransactionHistory ");

		ReversalTransactionHistory revTxnHistory = reversalTxnHistoryService.buildReversalTxnHistory(request,
				transactionHistory);
		log.info("revTxnHistory created for refund is: {}", revTxnHistory);
		
		if (TransactionType.CASHBACK.equals(transactionHistory.getTransactionType())) {
			log.info("Setting transaction action to DEBIT for cashback reversal");
			revTxnHistory.setTransactionAction(TransactionAction.DEBIT);
			revTxnHistory.setTransactionSubType(transactionHistory.getTransactionSubType());
		}

		AgentLevelData agentLevelData = AgentLevelData.builder().module(requestType)
				.customerId(transactionHistory.getCustomerId()).recordId(transactionHistory.getTransactionId()).build();
		agentLevelData.setL1AgentId(String.valueOf(agentDetail.getAgentDetailId()));
		agentLevelData.setL1AgentName(agentDetail.getAgentName());
		agentLevelData
				.setL1ApproveComment(reversalDto.getL1ApproveComment() == null ? ApplicationConstants.AUTO_APPROVED
						: reversalDto.getL1ApproveComment());

		agentLevelData.setL1ApproveReason(reversalDto.getL1ApproveReason() == null ? ApplicationConstants.AUTO_APPROVED
				: reversalDto.getL1ApproveReason());

		agentLevelData.setL1ApproveStatus(reversalDto.getL1ApproveStatus() == null ? ApprovalStatus.SUCCESS.name()
				: reversalDto.getL1ApproveStatus());

		agentLevelData.setL1ApproveDateTime(DateUtility.getCurrentTimeStamp());
		agentLevelData.setCustomerId(transactionHistory.getCustomerId());

		Ticket ticket = new Ticket();
		ticket.setTicketCategory(requestType.name());
		ticket.setCustomerId(String.valueOf(transactionHistory.getCustomerId()));
		ticket.setRequesterUserType(ApplicationConstants.MAKER.toUpperCase());
		ticket.setRequestDescription(reversalDto.getReversalReason());
		ticket.setRequestSubject(ApplicationConstants.TRANSACTIONS);
		ticket.setTicketData(Utility.getString(reversalDto));
		ticket.setL1Status(ApplicationConstants.APPROVED_STATUS);
		ticket.setL2Status(ApplicationConstants.PENDING_STATUS);
		ticket.setImageIds(reversalDto.getImageIds());
		ticket.setOrderId(reversalDto.getTransactionId());

		revTxnHistory.setVendorSettlementStatus(SettlementStatus.PENDING);
		revTxnHistory.setTransactionStatus(TransactionStatus.PENDING);
		revTxnHistory.setL1AgentId(agentLevelData.getL1AgentId());
		revTxnHistory.setL1AgentName(agentLevelData.getL1AgentName());
		revTxnHistory.setL1ApproveComment(agentLevelData.getL1ApproveComment());

		revTxnHistory.setL1ApproveDateTime(agentLevelData.getL1ApproveDateTime());
		revTxnHistory.setReversalChargeApplied(reversalDto.isReversalChargeApplied());
		revTxnHistory.setReversalWithCommission(reversalDto.isRevrsalWithCommission());
		revTxnHistory.setReversalReason(reversalDto.getReversalReason());


		modifyReversalTxnHistory(revTxnHistory);

		if (isMcTxn(revTxnHistory) || isLMTxn(revTxnHistory) || isRMTxn(revTxnHistory)) {
			revTxnHistory.setAutoReversal(reversalDto.isAutoReversal());
		}

		if (TransactionType.UTILITY_REVERSAL.equals(revTxnHistory.getTransactionType())) {
			revTxnHistory.setTransactionTotalAmount(transactionHistory.getTransactionTotalAmount());
			revTxnHistory.setTransactionFee(AmountUtility.convertAmount(transactionHistory.getVodafoneComission()));
			revTxnHistory.setVodafoneComission(
					reversalDto.isRevrsalWithCommission() ? transactionHistory.getVodafoneComission() : 0.0d);

			if (!reversalDto.isRevrsalWithCommission()) {
				revTxnHistory.setTransactionAmount(AmountUtility.calculateUtilityReversalTxnAmount(
						transactionHistory.getTransactionTotalAmount(), transactionHistory.getVodafoneComission()));
			}

			if (reversalDto.isRevrsalWithCommission()
					&& TransactionSubType.UTILITY_KARAWA.equals(transactionHistory.getTransactionSubType())) {
				revTxnHistory.setTransactionAmount(transactionHistory.getTransactionTotalAmount());
			}


		}

		if (TransactionType.FEE.equals(transactionHistory.getTransactionType())
				&& TransactionSubType.IBAN_REQUEST_FEE.equals(transactionHistory.getTransactionSubType())) {
			revTxnHistory.setTransactionSubType(TransactionSubType.IBAN_REQUEST_FEE);
		}

		agentLevelData = agentLevelDataRepository.save(agentLevelData);
		log.info("agentLevelData saved successfully: {}", agentLevelData);
		ticket.setAgentLevelDataId(String.valueOf(agentLevelData.getAgentLevelId()));
		SaveTicketResponse saveTicketResponse = coreTicketService.saveTicket(ticket);
		ValidatorUtility.isNotNull(saveTicketResponse, ResponseCodeConstants.EXCEPTION_CODE);

		log.info("Refund Ticket saved successfully: {}", saveTicketResponse);

		revTxnHistory.setTicketId(String.valueOf(saveTicketResponse.getTicketId()));
		revTxnHistory.setChannel(Utility.getChannel(request));
		
		log.info("revTxnHistory created for refund is: {}", revTxnHistory);

        if (TransactionType.FEE.equals(transactionHistory.getTransactionType())
                && TransactionSubType.IBAN_REQUEST_FEE.equals(transactionHistory.getTransactionSubType())
                || TransactionType.SALARY_DISBURSEMENT.equals(transactionHistory.getTransactionType())
                || TransactionType.CASHBACK.equals(transactionHistory.getTransactionType())) {
            reversalTransactionHistoryRepository.saveReversalTransactionHistory(revTxnHistory);
        } else if (TransactionType.SALARY_DISBURSAL.equals(transactionHistory.getTransactionType())) {
			reversalTransactionHistoryRepository.saveReversalTransactionHistory(revTxnHistory);
		} else {
			reversalTransactionHistoryRepository.saveReversalTransactionHistory(InitiateTransactionReversalDTO.builder()
					.transactionHistory(transactionHistory).reversalTransactionHistory(revTxnHistory)
					.transactionType(revTxnHistory.getTransactionType()).build());
		}

		if (agentAccessRights.getMakerChecker().equals(ApplicationConstants.NO_MC)
				&& (requestType.equals(BORequestType.SALARY_REVERSAL)
						|| requestType.equals(BORequestType.P2P_INWARD_REVERSAL))) {
			AgentActionDto agentActionDto = AgentActionDto.builder().approveReason("no_mc agent")
					.agentId(String.valueOf(agentDetail.getAgentDetailId()))
					.ticketId(Long.valueOf(revTxnHistory.getTicketId())).approveComment("auto-approved")
					.approveStatus(ApprovalStatus.SUCCESS).imageIds(reversalDto.getImageIds()).build();
			updateTicketService.updateTicket(request, agentActionDto);
			return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE, saveTicketResponse);
		}

		sendReversalInitiateNotification(transactionHistory);

		return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE, saveTicketResponse);
	}

	private static void modifyReversalTxnHistory(ReversalTransactionHistory revTxnHistory) {
		if(TransactionType.FUND_TRANSFER_REVERSAL.equals(revTxnHistory.getTransactionType())
				&& (!revTxnHistory.isReversalWithCommission())){
				revTxnHistory.setTransactionTotalAmount(revTxnHistory.getTransactionAmount());
				revTxnHistory.setTransactionFee(0d);
				revTxnHistory.setVodafoneComission(0d);
		}
	}

	private AgentAccessDetailMasterData getAgentAccessDetail(HttpServletRequest request, TicketRequest ticketRequest) {
		String agentId = Utility.getAgentId(request);
		ValidatorUtility.isNotNull(agentId, ResponseCodeConstants.INVALID_AGENT_ID);

		AgentDetail agentDetail = agentDetailRepository.findByAgentId(Long.valueOf(agentId));
		ValidatorUtility.isNotNull(agentDetail, ResponseCodeConstants.INVALID_AGENT_DETAILS);
		log.info("agentDetails found for agentId: {}", agentId);

		String module = ticketRequest.getAgentModule();
		AgentAccessRights agentAccessRights=null;
		if(module.contains(ApplicationConstants.COMMA)) {
			log.debug("Multiple modules detected as : {}", module);
			List<String> agentModuleList = Arrays.asList(module.split(ApplicationConstants.COMMA));
			List<AgentAccessRights> rights = agentAccessRightsRepository.findFirstByModuleInIgnoreCaseAndUserId(agentModuleList, agentId);
			agentAccessRights = rights.stream()
			        .max(Comparator.comparingInt(AgentTypeFactory::getPriority)) 
			        .orElse(null);
		}
		else {
			 agentAccessRights = agentAccessRightsRepository
					.findFirstByModuleIgnoreCaseAndUserId(module, agentId);
		}
		

		ValidatorUtility.isNotNull(agentAccessRights, ResponseCodeConstants.INVALID_AGENT_ACCESS_RIGHTS,
				new Object[] { agentId, ticketRequest.getAgentModule() });
		log.info("agentAccessRights found for agentId: {}", agentId);

		return AgentAccessDetailMasterData.builder().agentDetails(agentDetail).agentAccessRights(agentAccessRights)
				.build();
	}

	private void sendReversalInitiateNotification(TransactionHistory transactionHistory) {
		try {
			if (TransactionType.PEERTOPEER_INWARD_TRANSFER.equals(transactionHistory.getTransactionType())
					|| TransactionType.SSM_CUSTOMER_CASHIN.equals(transactionHistory.getTransactionType())) {

				Map<String, Object> additionalFields = new HashMap<>();
				additionalFields.put(EngagementConstants.BRAND_NAME, brandName);
				additionalFields.put(EngagementConstants.TRANSACTION_NAME,
						transactionHistory.getTransactionType().name());
				additionalFields.put(EngagementConstants.AMOUNT,
						String.valueOf(transactionHistory.getTransactionTotalAmount()));
				additionalFields.put(EngagementConstants.DATE_TIME,
						String.valueOf(transactionHistory.getTransactionDateTime()));
				additionalFields.put(EngagementConstants.TRANSACTION_REFERENCE_ID,
						transactionHistory.getTransactionId());
				additionalFields.put(EngagementConstants.CALL_CENTRE_HELPLINE, customerCareHelp);
				additionalFields.put(EngagementConstants.CALL_CENTRE_HELPLINE_SMS, smscustomerCareHelp);
				QueueDTO queueDTO = new QueueDTO();
				queueDTO.setTxnId(transactionHistory.getTransactionId());

				CustomerProfile profile = null;
				if (TransactionType.PEERTOPEER_INWARD_TRANSFER.equals(transactionHistory.getTransactionType())) {
					profile = customerProfileRepository.findByCustomerId(transactionHistory.getCustomerId());
					queueDTO.setCustomerId(transactionHistory.getCustomerId());
					queueDTO.setCodeConstant(EngagementConstants.P2P_INWARD_REVERSAL_INITIATED);
				}

				else if (TransactionType.SSM_CUSTOMER_CASHIN.equals(transactionHistory.getTransactionType())) {
					profile = customerProfileRepository.findByCustomerId(transactionHistory.getPayeeCustomerId());
					queueDTO.setCustomerId(transactionHistory.getPayeeCustomerId());
					queueDTO.setCodeConstant(EngagementConstants.CUSTOMER_CASHIN_REVERSAL_INITIATED);
				}

				if (profile != null) {
					additionalFields.put(EngagementConstants.MOBILE, profile.getMobile());
					additionalFields.put(EngagementConstants.CUST_NAME, profile.getFirstName());
				}

				queueDTO.setAdditionalFields(additionalFields);
				producer.sendEmailAndSmsToTopic(queueDTO);
			}

		} catch (Exception e) {
			log.error("Error in sendReversalInitiateNotification: {}, {}", e.getMessage(),
					ExceptionUtils.getStackTrace(e));
		}
	}

	private AgentDetail getAgentDetail(HttpServletRequest request, TicketRequest ticketRequest) {
		String agentId = Utility.getAgentId(request);
		ValidatorUtility.isNotNull(agentId, ResponseCodeConstants.INVALID_AGENT_ID);

		AgentDetail agentDetail = agentDetailRepository.findByAgentId(Long.valueOf(agentId));
		ValidatorUtility.isNotNull(agentDetail, ResponseCodeConstants.INVALID_AGENT_DETAILS);
		log.info("agentDetails found for agentId: {}", agentId);

		String module = ticketRequest.getAgentModule();
		AgentAccessRights agentAccessRights=null;
		if(module.contains(ApplicationConstants.COMMA)) {
			log.debug("Multiple modules detected as : {}", module);
			List<String> agentModuleList = Arrays.asList(module.split(ApplicationConstants.COMMA));
			List<AgentAccessRights> rights = agentAccessRightsRepository.findFirstByModuleInIgnoreCaseAndUserId(agentModuleList, agentId);
			agentAccessRights = rights.stream()
			        .max(Comparator.comparingInt(AgentTypeFactory::getPriority)) 
			        .orElse(null);
		}
		else {
			 agentAccessRights = agentAccessRightsRepository
					.findFirstByModuleIgnoreCaseAndUserId(module, agentId);
		}
		ValidatorUtility.isNotNull(agentAccessRights, ResponseCodeConstants.INVALID_AGENT_ACCESS_RIGHTS,
				new Object[] { agentId, ticketRequest.getAgentModule() });
		log.info("agentAccessRights found for agentId: {}", agentId);
		return agentDetail;
	}

	private void validateTransactionHistory(TransactionHistory txnHistory) {
		if (TransactionType.FUND_TRANSFER.equals(txnHistory.getTransactionType())) {
			if (DateUtility.getHourDifference(txnHistory.getTransactionDateTime().getTime(),
					System.currentTimeMillis()) > fundTransferReversalTime) {
				throw new ValidationException(ResponseCodeConstants.REVERSAL_TIME_THRESHOLD_EXCEEDED);
			} else
				return;
		}

		if ((ApplicationConstants.LM.equalsIgnoreCase(txnHistory.getNar4ReferenceNum())
				|| ApplicationConstants.RM.equalsIgnoreCase(txnHistory.getNar4ReferenceNum()))
				&& TransactionType.REMITTANCE.equals(txnHistory.getTransactionType())
				&& TransactionStatus.SUCCESS.equals(txnHistory.getTransactionStatus()))
			throw new ValidationException(ResponseCodeConstants.ONLY_PENDING_TXN_ALLOWED_FOR_REVERSAL);

		if (!(ApplicationConstants.LM.equalsIgnoreCase(txnHistory.getNar4ReferenceNum())
				|| ApplicationConstants.RM.equalsIgnoreCase(txnHistory.getNar4ReferenceNum()))
				&& !TransactionStatus.SUCCESS.equals(txnHistory.getTransactionStatus()))
			throw new ValidationException(ResponseCodeConstants.ONLY_SUCCESS_TXN_ALLOWED_FOR_REVERSAL);

		if (TransactionType.PEERTOPEER_INWARD_TRANSFER.equals(txnHistory.getTransactionType())
                || TransactionType.PEERTOMERCHANT_INWARD_TRANSFER.equals(txnHistory.getTransactionType())) {
			if (!DateUtility.txnTimeValid(txnHistory.getTransactionDateTime(), p2pInwardreversalTimeThreshold)) {
				log.info(
						"validateTxnHistory PEERTOPEER_TRANSFER_INWARD_REVERSAL, p2pInwardreversalTimeThreshold reached ");
				throw new ValidationException(ResponseCodeConstants.REVERSAL_TIME_THRESHOLD_EXCEEDED);
			}
			if (Optional.ofNullable(txnHistory.getVendorSettlementId()).isPresent()) {
				log.info("validateTxnHistory PEERTOPEER_TRANSFER_INWARD_REVERSAL , settlementId present :{}",
						txnHistory.getVendorSettlementId());
				throw new ValidationException(ResponseCodeConstants.REVERSAL_ALREADY_DONE);
			}
			if (!Optional.ofNullable(txnHistory.getPayeeCustomerId()).isPresent()
					|| !Optional.ofNullable(txnHistory.getPayeeMobileNum()).isPresent()) {
				throw new ValidationException(ResponseCodeConstants.PAYEE_DETAILS_NOT_FOUND);
			}
		} else if (TransactionType.UTILITY.equals(txnHistory.getTransactionType())) {

			if (TransactionSubType.RECHARGE_POSTPAID_MERCHANT.equals(txnHistory.getTransactionSubType()) ||
					TransactionSubType.RECHARGE_POSTPAID_MERCHANT.equals(txnHistory.getTransactionSubType())) {
				throw new ValidationException(ResponseCodeConstants.TXN_TYPE_NOT_ALLOWED_FOR_REVERSAL);
			}

			if (!DateUtility.getDaysDifference(txnHistory.getTransactionDateTime(),
					getConfiguredDaysForVendor(txnHistory.getTransactionSubType()))) {
				log.info(
						"validateTxnHistory Utility reversal threshold reached for vendor:{}",
						txnHistory.getTransactionSubType());
				throw new ValidationException(ResponseCodeConstants.REVERSAL_TIME_THRESHOLD_EXCEEDED);
			}
		} else if (TransactionType.FEE.equals(txnHistory.getTransactionType())
				&& TransactionSubType.IBAN_REQUEST_FEE.equals(txnHistory.getTransactionSubType())) {
			if (txnHistory.getVodaSettlementStatus() != null
					&& txnHistory.getVodaSettlementStatus().equals(SettlementStatus.SUCCESS)) {
				throw new ValidationException(ResponseCodeConstants.SETTLEMENT_ALREADY_DONE);
			}
		} else if (TransactionType.SALARY_DISBURSAL.equals(txnHistory.getTransactionType())) {
			if (txnHistory.getVodaSettlementStatus() != null
					&& txnHistory.getVodaSettlementStatus().equals(SettlementStatus.SUCCESS)) {
				throw new ValidationException(ResponseCodeConstants.SETTLEMENT_ALREADY_DONE);
			}
		} else if (TransactionType.SALARY_DISBURSEMENT.equals(txnHistory.getTransactionType())) {
			if (!DateUtility.getDaysDifference(txnHistory.getTransactionDateTime(), salaryDisbursementreversalTimeThreshold)) {
				log.info("validateTxnHistory SALARY_DISBURSEMENT_VALIDATION, salaryDisbursementreversalTimeThreshold reached ");
				throw new ValidationException(ResponseCodeConstants.REVERSAL_TIME_THRESHOLD_EXCEEDED);
			}
		} else if (TransactionType.CASHBACK.equals(txnHistory.getTransactionType())) {
			if (!DateUtility.getDaysDifference(txnHistory.getTransactionDateTime(), cashbackReversalTimeThreshold)) {
				log.info("validateTxnHistory CASHBACK_VALIDATION, cashbackReversalTimeThreshold reached ");
				throw new ValidationException(ResponseCodeConstants.REVERSAL_TIME_THRESHOLD_EXCEEDED);
			}
		}	
		else {
			if (!isTxnTypeValid(txnHistory.getTransactionType(), txnHistory.getNar4ReferenceNum()))
				throw new ValidationException(ResponseCodeConstants.TXN_TYPE_NOT_ALLOWED_FOR_REVERSAL);
			if (validateTxnHistory(txnHistory))
				throw new ValidationException(ResponseCodeConstants.REVERSAL_TIME_THRESHOLD_EXCEEDED);
		}

	}

	private boolean isTxnTypeValid(TransactionType txnType, String nar4RefNo) {

		return ((TransactionType.REMITTANCE.equals(txnType) && ("GE".equalsIgnoreCase(nar4RefNo)
				|| "MC".equalsIgnoreCase(nar4RefNo) || "LM".equalsIgnoreCase(nar4RefNo)
				|| "RM".equalsIgnoreCase(nar4RefNo)))
				|| TransactionType.PEERTOBANK_TRANSFER.equals(txnType) || TransactionType.BANK_CASHOUT.equals(txnType)
				|| TransactionType.FUND_TRANSFER.equals(txnType)
				|| TransactionType.SSM_CUSTOMER_CASHIN.equals(txnType) || TransactionType.REMITTANCE.equals(txnType)
				|| TransactionType.MERCHANT_TO_BANK.equals(txnType))
                || TransactionType.PEERTOMERCHANT_INWARD_TRANSFER.equals(txnType)
                || TransactionType.PEERTOPEER_INWARD_TRANSFER.equals(txnType);
	}

	private boolean validateTxnHistory(TransactionHistory txnHistory) {

		return ((isGETxn(txnHistory) || isMCTxn(txnHistory) || isLMTxn(txnHistory) || isRMTxn(txnHistory))
				&& !DateUtility.txnTimeValid(txnHistory.getTransactionDateTime(), geTxnreversalTimeThreshold))
				|| (!(isGETxn(txnHistory) || isMCTxn(txnHistory) || isLMTxn(txnHistory) || isRMTxn(txnHistory))
						&& !DateUtility.txnTimeValid(txnHistory.getTransactionDateTime(), cbTxnreversalTimeThreshold));
	}

	private boolean isMcTxn(ReversalTransactionHistory reversalTxnHistory) {
		return ApplicationConstants.MC.equals(reversalTxnHistory.getNar4ReferenceNum());
	}

	private boolean isLMTxn(ReversalTransactionHistory reversalTxnHistory) {
		return ApplicationConstants.LM.equals(reversalTxnHistory.getNar4ReferenceNum());
	}

	private boolean isGETxn(TransactionHistory txnHistory) {
		return ApplicationConstants.GE.equals(txnHistory.getNar4ReferenceNum());
	}

	private boolean isLMTxn(TransactionHistory txnHistory) {
		return ApplicationConstants.LM.equals(txnHistory.getNar4ReferenceNum());
	}

	private boolean isMCTxn(TransactionHistory txnHistory) {
		return ApplicationConstants.MC.equals(txnHistory.getNar4ReferenceNum());
	}
	
	private boolean isRMTxn(TransactionHistory txnHistory) {
		return ApplicationConstants.RM.equals(txnHistory.getNar4ReferenceNum());
	}
	
	private boolean isRMTxn(ReversalTransactionHistory reversalTxnHistory) {
		return ApplicationConstants.RM.equals(reversalTxnHistory.getNar4ReferenceNum());
	}

	@Override
	public ResponseDTO createCompletionTicket(HttpServletRequest request, @Valid TransactionIdDto transactionIdDto) {
		TransactionHistory transactionHistory = transactionHistoryRepository
				.findFirstByTransactionId(transactionIdDto.getTransactionId());
		ValidatorUtility.isNotNull(transactionHistory, ResponseCodeConstants.INVALID_REQUEST_CODE);

		if(ObjectUtils.isEmpty(transactionIdDto.getTransactionType())) {
			log.info("Setting transaction type as : {}", transactionHistory.getTransactionType());
			transactionIdDto.setTransactionType(transactionHistory.getTransactionType());
		}
		if (!TransactionStatus.PENDING.equals(transactionHistory.getTransactionStatus())) {
			log.info("transaction is already completed");
			throw new ValidationException(ResponseCodeConstants.TXN_ALREADY_COMPLETED);
		}

		if (StringUtils.isNotBlank(transactionHistory.getTicketNum())) {
			log.info("Ticket Already created for transactionId: {}, ticketId: {}", transactionIdDto.getTransactionId(),
					transactionHistory.getTicketNum());
			throw new ValidationException(ResponseCodeConstants.TICKET_ALREADY_CREATED,
					new Object[] { transactionHistory.getTicketNum() });
		}

		BORequestType requestType = transactionIdDto.getTicketCategory();
		TicketRequest ticketRequest = ticketRequestFactory.getInstance(requestType);
		ValidatorUtility.isNotNull(ticketRequest, ResponseCodeConstants.INVALID_TICKET_CATEGORY);

		AgentDetail agentDetail = getAgentDetail(request, ticketRequest);
		if (transactionIdDto.getL1ApproveStatus() != null
				&& (TransactionStatus.FAILURE.name().equals(transactionIdDto.getL1ApproveStatus())
						|| TransactionStatus.REJECTED.name().equals(transactionIdDto.getL1ApproveStatus()))) {
			transactionIdDto.setL1ApproveStatus(TransactionStatus.REJECTED.name());
		}

		AgentLevelData agentLevelData = AgentLevelData.builder().module(requestType)
				.customerId(transactionHistory.getCustomerId()).recordId(transactionHistory.getTransactionId()).build();
		agentLevelData.setL1AgentId(String.valueOf(agentDetail.getAgentDetailId()));
		agentLevelData.setL1AgentName(agentDetail.getAgentName());
		agentLevelData.setL1ApproveComment(
				transactionIdDto.getL1ApproveComment() != null ? transactionIdDto.getL1ApproveComment()
						: ApplicationConstants.AUTO_APPROVED);
		agentLevelData.setL1ApproveReason(
				transactionIdDto.getL1ApproveReason() != null ? transactionIdDto.getL1ApproveReason()
						: ApplicationConstants.AUTO_APPROVED);
		agentLevelData.setL1ApproveStatus(
				transactionIdDto.getL1ApproveStatus() != null ? transactionIdDto.getL1ApproveStatus()
						: ApprovalStatus.SUCCESS.name());
		agentLevelData.setL1ApproveDateTime(DateUtility.getCurrentTimeStamp());
		agentLevelData.setCustomerId(transactionHistory.getCustomerId());

		Ticket ticket = new Ticket();
		ticket.setTicketCategory(requestType.name());
		ticket.setCustomerId(String.valueOf(transactionHistory.getCustomerId()));
		ticket.setRequesterUserType(
				transactionIdDto.getRequesterUserType() != null ? transactionIdDto.getRequesterUserType()
						: AgentLevel.L1.name());
		ticket.setRequestDescription(transactionIdDto.getRequestDescription());
		ticket.setRequestSubject(transactionIdDto.getRequestSubject() != null ? transactionIdDto.getRequestSubject()
				: ApplicationConstants.TRANSACTIONS);
		ticket.setTicketData(Utility.getString(transactionIdDto));
		ticket.setL1Status(transactionIdDto.getL1ApproveStatus() != null ? transactionIdDto.getL1ApproveStatus()
				: ApplicationConstants.APPROVED_STATUS);
		ticket.setL2Status(transactionIdDto.getL2ApproveStatus() != null ? transactionIdDto.getL2ApproveStatus()
				: ApplicationConstants.PENDING_STATUS);
		ticket.setInitiatedBy(transactionIdDto.getInitiatedBy());
		ticket.setImageIds(transactionIdDto.getImageIds());
		ticket.setOrderId(transactionIdDto.getTransactionId());
		ticket.setNationality(transactionIdDto.getNationality());

		agentLevelData = agentLevelDataRepository.save(agentLevelData);
		log.info("agentLevelData saved successfully: {}", agentLevelData);
		ticket.setAgentLevelDataId(String.valueOf(agentLevelData.getAgentLevelId()));
		SaveTicketResponse saveTicketResponse = coreTicketService.saveTicket(ticket);
		ValidatorUtility.isNotNull(saveTicketResponse, ResponseCodeConstants.EXCEPTION_CODE);

		transactionHistory.setTicketNum(String.valueOf(saveTicketResponse.getTicketId()));

		transactionHistoryRepository.save(transactionHistory);

		return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE, saveTicketResponse);
	}

	@Override
	public ResponseDTO createM2MTicket(HttpServletRequest request, MerchantTransferDTO m2mDto) {
		BORequestType requestType = BORequestType.B2B_MONEY_MOVEMENT;
		TicketRequest ticketRequest = ticketRequestFactory.getInstance(requestType);
		ValidatorUtility.isNotNull(ticketRequest, ResponseCodeConstants.INVALID_TICKET_CATEGORY);

		String agentId = m2mDto.getAgentId();
		ValidatorUtility.isNotNull(agentId, ResponseCodeConstants.INVALID_AGENT_ID);

		AgentDetail agentDetail = agentDetailRepository.findByAgentId(Long.valueOf(agentId));
		ValidatorUtility.isNotNull(agentDetail, ResponseCodeConstants.INVALID_AGENT_DETAILS);
		log.info("agentDetails found for agentId: {}", agentId);

		String module = ticketRequest.getAgentModule();
		AgentAccessRights agentAccessRights=null;
		if(module.contains(ApplicationConstants.COMMA)) {
			log.debug("Multiple modules detected as : {}", module);
			List<String> agentModuleList = Arrays.asList(module.split(ApplicationConstants.COMMA));
			List<AgentAccessRights> rights = agentAccessRightsRepository.findFirstByModuleInIgnoreCaseAndUserId(agentModuleList, agentId);
			agentAccessRights = rights.stream()
			        .max(Comparator.comparingInt(AgentTypeFactory::getPriority)) 
			        .orElse(null);
		}
		else {
			 agentAccessRights = agentAccessRightsRepository
					.findFirstByModuleIgnoreCaseAndUserId(module, agentId);
		}
		
		
		ValidatorUtility.isNotNull(agentAccessRights, ResponseCodeConstants.INVALID_AGENT_ACCESS_RIGHTS,
				new Object[] { agentId, ticketRequest.getAgentModule() });
		log.info("agentAccessRights found for agentId: {}", agentId);

		AgentLevelData agentLevelData = AgentLevelData.builder().module(requestType).customerId(m2mDto.getCustomerId())
				.recordId(String.valueOf(m2mDto.getCustomerId())).build();
		agentLevelData.setL1AgentId(String.valueOf(agentDetail.getAgentDetailId()));
		agentLevelData.setL1AgentName(agentDetail.getAgentName());
		agentLevelData.setL1ApproveComment(ApplicationConstants.AUTO_APPROVED);
		agentLevelData.setL1ApproveReason(ApplicationConstants.AUTO_APPROVED);
		agentLevelData.setL1ApproveStatus(ApprovalStatus.SUCCESS.name());
		agentLevelData.setL1ApproveDateTime(DateUtility.getCurrentTimeStamp());
		agentLevelData.setCustomerId(m2mDto.getCustomerId());

		Ticket ticket = new Ticket();
		ticket.setTicketCategory(requestType.name());
		ticket.setCustomerId(String.valueOf(m2mDto.getCustomerId()));
		ticket.setRequesterUserType(ApplicationConstants.MAKER.toUpperCase());
		ticket.setRequestDescription("M2M Ticket creation");
		ticket.setRequestSubject("Ticket for M2M");
		ticket.setTicketData(Utility.getString(m2mDto));
		ticket.setL1Status(ApplicationConstants.APPROVED_STATUS);
		ticket.setL2Status(ApplicationConstants.PENDING_STATUS);

		agentLevelData = agentLevelDataRepository.save(agentLevelData);
		log.info("agentLevelData saved successfully: {}", agentLevelData);
		ticket.setAgentLevelDataId(String.valueOf(agentLevelData.getAgentLevelId()));
		SaveTicketResponse saveTicketResponse = coreTicketService.saveTicket(ticket);
		ValidatorUtility.isNotNull(saveTicketResponse, ResponseCodeConstants.EXCEPTION_CODE);

		return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE, saveTicketResponse);
	}

	public  Integer getConfiguredDaysForVendor(TransactionSubType transactionSubType) {
		switch (transactionSubType) {
			case RECHARGE_POSTPAID:
			case RECHARGE_POSTPAID_MERCHANT:
				return postpaidReversalTime;
			case RECHARGE_PREPAID:
			case RECHARGE_PREPAID_MERCHANT:
				return prepaidReversalTime;
			case QATAR_COOL:
				return qatarCoolReversalTime;
			case KAHRAMAA:
				return kahramaaReversalTime;
			case UTILITY_KARAWA:
				return karawaReversalTime;
			default:
				return null;
		}
	}

}
