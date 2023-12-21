package com.finnomo.mw.service.impl;

import java.util.List;

import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.APIConstants;
import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.CustomerWallet;
import com.finnomo.mw.core.model.TransactionHistory;
import com.finnomo.mw.core.repo.AgentLevelDataRepository;
import com.finnomo.mw.core.repo.CustomerWalletRepository;
import com.finnomo.mw.core.repo.TransactionHistoryRepository;
import com.finnomo.mw.dto.FetchDto;
import com.finnomo.mw.dto.OrganizationFetchMasterDataObject;
import com.finnomo.mw.dto.RegulatoryResponseDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.SearchUserTicketDTO;
import com.finnomo.mw.dto.UserTicketEntity;
import com.finnomo.mw.entity.QcbResponseCodeMaster;
import com.finnomo.mw.enums.ActionType;
import com.finnomo.mw.enums.RegulatoryRequestType;
import com.finnomo.mw.model.MWRegulatoryRequest;
import com.finnomo.mw.model.MWRequestResponseLogger;
import com.finnomo.mw.mw.repo.MWRegulatoryRequestRepository;
import com.finnomo.mw.mw.repo.MWRequestResponseRepository;
import com.finnomo.mw.mw.repo.QcbResponseCodeRepository;
import com.finnomo.mw.service.AdditionalTicketInfo;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class AdditionalTicketInfoImpl implements AdditionalTicketInfo {

	@Value("${mw.profile.rest.url}")
	private String mwProfileUrl;
	
	@Autowired
	private MWRegulatoryRequestRepository regulatoryRequestRepo;

	@Autowired
	private MWRequestResponseRepository reqRespLoggerRepo;

	@Autowired
	private QcbResponseCodeRepository responseCodeRepo;

	@Autowired
	private AgentLevelDataRepository agentLevelDataRepo;
	
	@Autowired
	private TransactionHistoryRepository txnHistoryRepo;
	
	@Autowired
	private ObjectMapper mapper;
	
	@Autowired
	private WebClientUtility webClientUtility;
	
	@Autowired
	private WebClient.Builder webClientBuilder;
	
	@Autowired
	private CustomerWalletRepository customerWalletRepo;

	@Override
	public void getQcbRequestResponseDetails(UserTicketEntity ticket) {
		RegulatoryResponseDTO qcbResponse = RegulatoryResponseDTO.builder().build();
		if (null != ticket.getCustomerId()) {
			MWRegulatoryRequest regulatoryRequest = regulatoryRequestRepo
					.findFirstByCustomerIdAndActionAndRegulatoryRequestType(Long.valueOf(ticket.getCustomerId()),
							ActionType.DE_REGISTRATION, RegulatoryRequestType.QCB);
			if (!ObjectUtils.isEmpty(regulatoryRequest)) {
				qcbResponse.setReferanceId(regulatoryRequest.getReferenceId());
				if (!ObjectUtils.isEmpty(regulatoryRequest) && null != regulatoryRequest.getMessageId()) {
					MWRequestResponseLogger reqRespLog = reqRespLoggerRepo
							.findFirstByOriginalMessageId(regulatoryRequest.getMessageId());
					qcbResponse.setMessageId(reqRespLog.getOriginalMessageId());
					qcbResponse.setRegulatoryRejectCode(reqRespLog.getResponseCode());
					if (!ObjectUtils.isEmpty(reqRespLog)) {
						QcbResponseCodeMaster qcbResponseCodes = responseCodeRepo
								.findByResponseCode(reqRespLog.getResponseCode());
						qcbResponse.setRegulatoryRejectReason(qcbResponseCodes.getResponseReason());
						ticket.setQcbData(qcbResponse);
					}
				}
			} else {
				log.error("original message id is not present in regulatory request");
			}
		} else {
			log.error("Customer id not present in ticket details");
		}
	}

	public void fetchStoreData(CustomerProfile profile, UserTicketEntity ticket) {
		OrganizationFetchMasterDataObject organizationDTO = null;
		try {
			HttpHeaders headers = new HttpHeaders();
			headers.set("Content-Type", "application/json");
			FetchDto fetchDTO = FetchDto.builder().organizationId(String.valueOf(profile.getCustomerId())).build();
			String uri = mwProfileUrl.concat(APIConstants.API_VERSIONING).concat(APIConstants.FETCH)
					.concat(APIConstants.ORGANIZATION).concat(APIConstants.STORE);
			log.info("URI to hit : {}", uri);
			ResponseDTO responseEntity = webClientBuilder.build().post().uri(uri).bodyValue(fetchDTO).retrieve()
					.bodyToMono(ResponseDTO.class).block();
			webClientUtility.checkCoreException(responseEntity);
			log.info("converting to organiztionFetchMasterDataObject dto");
			organizationDTO = webClientUtility.getFirstInstance(responseEntity,
					OrganizationFetchMasterDataObject.class);
			if (null != organizationDTO && !organizationDTO.getStoreList().isEmpty()) {
				log.info("Inserting store data in ticket dto");
				ticket.setStoreList(organizationDTO.getStoreList());
			}
		} catch (Exception e) {
			log.error("Error occured while fetching store : {}", ExceptionUtils.getStackTrace(e));
		}

	}

	@Override
	public void updateAgentTypeBasedTicket(List<UserTicketEntity> userTicket, SearchUserTicketDTO data) {
		if(null != data.getTicketType() && data.getTicketType().equalsIgnoreCase("l1")) {
			log.info("Searching ticket for L1 agent");
			for(int i =0; i < userTicket.size() ;i++ ) {
				if(!userTicket.get(i).getL2Status().equals("PENDING")) {
					userTicket.remove(userTicket.get(i));
				}
			}
		}
		else {
			log.info("Searching ticket for L2 agent");
		}
	}

	@Override
	public void getTransactionDetails(UserTicketEntity ticket) {
		try {
			AgentLevelData agentLevelData = agentLevelDataRepo
					.findByAgentLevelId(Long.valueOf(ticket.getAgentLevelDataId()));
			if (!ObjectUtils.isEmpty(agentLevelData) && null != agentLevelData.getRecordId()) {
				TransactionHistory txnHistory = txnHistoryRepo.findFirstByTransactionId(agentLevelData.getRecordId());
				log.info("txn history data : {}", mapper.writeValueAsString(txnHistory));
				ticket.setTxnHistory(txnHistory);
				log.info("Transaction data set successfully");
			}
		} catch (Exception e) {
			log.error(ExceptionUtils.getStackTrace(e));
		}
	}

	@Override
	public void getCustomerWalletDetails(UserTicketEntity ticket) {
		log.info("Fetching customer wallet details for customer id : {}", ticket.getCustomerId());
		CustomerWallet customerWallet = customerWalletRepo.findByCustomerId(Long.valueOf(ticket.getCustomerId()));
		if (!ObjectUtils.isEmpty(customerWallet)) {
			log.info("Setting customer wallet details");
			ticket.setCustomerWallet(customerWallet);
		}
	}

}
