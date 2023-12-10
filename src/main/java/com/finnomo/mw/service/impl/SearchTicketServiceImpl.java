package com.finnomo.mw.service.impl;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.finnomo.mw.constants.APIConstants;
import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.CustomerProfile.UserType;
import com.finnomo.mw.core.repo.AgentLevelDataRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.dto.FetchDto;
import com.finnomo.mw.dto.OrganizationFetchMasterDataObject;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.SearchUserTicketDTO;
import com.finnomo.mw.dto.UserTicketEntity;
import com.finnomo.mw.enums.BORequestType;
import com.finnomo.mw.service.AdditionalTicketInfo;
import com.finnomo.mw.service.SearchTicketService;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class SearchTicketServiceImpl implements SearchTicketService{
	
	@Autowired
	private WebClientUtility webClientUtility;
	
	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;
	
	@Autowired
	private AdditionalTicketInfo additionalTicketInfo;
	
	@Autowired
	private CustomerProfileRepository customerProfileRepo;
	
	
	@Override
	public ResponseEntity<Object> searchTicket(HttpServletRequest request, String url, SearchUserTicketDTO data, Map<String, String> urlParams) {
		ResponseDTO responseDTO = null;
		try {
			if(null != data.getAssignedTo() && data.getAssignedTo().equalsIgnoreCase(ApplicationConstants.ALL)) {
				log.info("Searching ticket for agent id : {}", data.getAssignedTo());
				data.setTechUserId(Long.valueOf(Utility.getAgentId(request)));
			}
		
			responseDTO = webClientUtility.searchTicket(url, data, urlParams);
			log.info("Response from core ticket is : {}", responseDTO.getStatusCode());
			List<UserTicketEntity> userTicket = webClientUtility.getInstances(responseDTO, UserTicketEntity.class);
			log.info("Number of tickets fetched : {}", userTicket.size());
			if (null != data.getTicketType() && ObjectUtils.isEmpty(data.getTicketType())) {
				additionalTicketInfo.updateAgentTypeBasedTicket(userTicket, data);
			}
			List<UserTicketEntity> userTicketData = new ArrayList<>();
			if (!ObjectUtils.isEmpty(userTicket)) {
				userTicketData = webClientUtility.getInstances(responseDTO, UserTicketEntity.class);
				for (UserTicketEntity ticket : userTicketData) {
					if (isAdditionalFieldRequired(ticket)) {
						log.info("Fetching qcb related data");
						additionalTicketInfo.getQcbRequestResponseDetails(ticket);
					}
					if(isTransactionalTicket(ticket)) {
						log.info("Fetching transaction related data");
						additionalTicketInfo.getTransactionDetails(ticket);
						log.info("Fetching wallet related data");
						additionalTicketInfo.getCustomerWalletDetails(ticket);
					}
					CustomerProfile customerProfile = customerProfileRepo.findByCustomerId(Long.valueOf(ticket.getCustomerId()));
					if(!ObjectUtils.isEmpty(customerProfile) && !UserType.CUSTOMER.equals(customerProfile.getUserType())) {
						log.info("Fetching store related data");
						additionalTicketInfo.fetchStoreData(customerProfile, ticket);
					}
				}
			}
			log.info("Setting data to send response");
			if (!ObjectUtils.isEmpty(responseDTO)) {
				responseDTO.setData(userTicketData);
				return new ResponseEntity<>(responseDTO, HttpStatus.OK);
			}
			return new ResponseEntity<>(responseDTO, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error occured while searching ticket : {}", ExceptionUtils.getStackTrace(e));
			return new ResponseEntity<>(responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE), HttpStatus.OK);
		}

	}
	
	private boolean isAdditionalFieldRequired(UserTicketEntity ticket) {
		return ticket.getTicketCategory().equals(BORequestType.DEREGISTRATION.name())
		|| ticket.getTicketCategory().equals(BORequestType.ORG_UPDATE_MOBILE_NUMBER.name())
		|| ticket.getTicketCategory().equals(BORequestType.RESUBMIT_KYC.name());
	}
	
	private boolean isTransactionalTicket(UserTicketEntity ticket) {
		return (ticket.getRequestSubject().equalsIgnoreCase("TRANSACTIONS")
				|| ticket.getTicketCategory().equals("AML REJECT TRANSACTION"));
	}

}
