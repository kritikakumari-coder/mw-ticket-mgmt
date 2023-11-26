package com.finnomo.mw.service.impl;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.SearchUserTicketDTO;
import com.finnomo.mw.dto.UserTicketEntity;
import com.finnomo.mw.enums.BORequestType;
import com.finnomo.mw.service.AdditionalTicketInfo;
import com.finnomo.mw.service.SearchTicketService;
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
	
	
	@Override
	public ResponseEntity<Object> searchTicket(String url, SearchUserTicketDTO data, Map<String, String> urlParams) {
		ResponseDTO responseDTO = null;
		try {
			
			responseDTO = webClientUtility.searchTicket(url, data, urlParams);

			List<UserTicketEntity> userTicket = webClientUtility.getInstances(responseDTO, UserTicketEntity.class);
			
			List<UserTicketEntity> userTicketData = new ArrayList<>();
			if (!ObjectUtils.isEmpty(userTicket)) {
				userTicketData = webClientUtility.getInstances(responseDTO, UserTicketEntity.class);
				for (UserTicketEntity ticket : userTicketData) {
					if (isAdditionalFieldRequired(ticket)) {
						additionalTicketInfo.getQcbRequestResponseDetails(ticket);
					}
				}
			}
			if (!ObjectUtils.isEmpty(responseDTO)) {
				responseDTO.setData(userTicketData);
				return new ResponseEntity<>(responseDTO, HttpStatus.OK);
			}
			return new ResponseEntity<>(responseDTO, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error occured while searching ticket : {}", e.getMessage());
			return new ResponseEntity<>(responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE), HttpStatus.OK);
		}

	}
	
	private boolean isAdditionalFieldRequired(UserTicketEntity ticket) {
		return ticket.getTicketCategory().equals(BORequestType.DEREGISTRATION.name())
		|| ticket.getTicketCategory().equals(BORequestType.ORG_UPDATE_MOBILE_NUMBER.name())
		|| ticket.getTicketCategory().equals(BORequestType.RESUBMIT_KYC.name());
	}

}
