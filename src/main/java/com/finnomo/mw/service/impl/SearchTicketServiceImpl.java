package com.finnomo.mw.service.impl;


import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.SearchUserTicketDTO;
import com.finnomo.mw.dto.UserTicketEntity;
import com.finnomo.mw.service.SearchTicketAdditionalDetails;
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
	private SearchTicketFactory searchTicketFactory;
	
	
	@Override
	public ResponseEntity<Object> searchTicket(HttpServletRequest request, String url, SearchUserTicketDTO data, Map<String, String> urlParams) {
		ResponseDTO responseDTO = null;
		try {
			if(null != data.getAssignedTo() && !data.getAssignedTo().equalsIgnoreCase(ApplicationConstants.ALL)) {
				log.info("Searching ticket for agent id : {}", data.getAssignedTo());
				data.setTechUserId(Long.valueOf(Utility.getAgentId(request)));
			}
		
			responseDTO = webClientUtility.searchTicket(url, data, urlParams);
			log.info("Response from core ticket is : {}", responseDTO.getStatusCode());
			List<UserTicketEntity> userTicket = webClientUtility.getInstances(responseDTO, UserTicketEntity.class);
			for(UserTicketEntity ticket : userTicket) {
				SearchTicketAdditionalDetails additionalDetails = searchTicketFactory.getInstance(ticket);
				if(!ObjectUtils.isEmpty(additionalDetails)) {
					additionalDetails.getAdditionalDetails(ticket);
				}
			}
			return new ResponseEntity<>(responseDTO, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error occured while searching ticket : {}", ExceptionUtils.getStackTrace(e));
			return new ResponseEntity<>(responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE), HttpStatus.OK);
		}

	}
	
}
