package com.finnomo.mw.service.impl;


import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.SearchUserTicketDTO;
import com.finnomo.mw.dto.UserTicketEntity;
import com.finnomo.mw.dto.UserTicketEntitySearch;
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
	public ResponseDTO searchTicket(HttpServletRequest request, String url, SearchUserTicketDTO data,
			Map<String, String> urlParams) {
		ResponseDTO responseDTO = null;
		List<UserTicketEntity> userTicket = new ArrayList<>();
		List<UserTicketEntitySearch> userTicketEntitySearchList = new ArrayList<>();
		try {
			if (null != data.getAssignedTo() && !data.getAssignedTo().equalsIgnoreCase(ApplicationConstants.ALL)) {
				log.info("Searching ticket for agent id : {}", data.getAssignedTo());
				data.setTechUserId(Long.valueOf(Utility.getAgentId(request)));
			}
			log.info("Searching ticket from core");
			responseDTO = webClientUtility.searchTicket(url, data, urlParams);
			userTicket = webClientUtility.getInstances(responseDTO, UserTicketEntity.class);
			if (!ObjectUtils.isEmpty(userTicket)) {
				log.info("Number of tickets are : {}", userTicket.size());
				for (UserTicketEntity ticket : userTicket) {	
					log.info("Taking additional actions on ticket id : {}", ticket.getTicketId());
					SearchTicketAdditionalDetails additionalDetails = searchTicketFactory.getInstance(ticket);
					if (!ObjectUtils.isEmpty(additionalDetails)) {
						additionalDetails.getAdditionalDetails(ticket);
					}

					UserTicketEntitySearch searchTicket = new UserTicketEntitySearch();

					BeanUtils.copyProperties(ticket,searchTicket);
					searchTicket.setRequestDate(ticket.getRequestDate().toString());
			        dateFormatting(searchTicket);
			        userTicketEntitySearchList.add(searchTicket);
				}

			}
			responseDTO.setData(userTicketEntitySearchList);
			return responseDTO;
		} catch (Exception e) {
			log.error("Error occured while searching ticket : {}", ExceptionUtils.getStackTrace(e));
			return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
		}

	}
	
	public void dateFormatting(UserTicketEntitySearch searchTicket) {
		try {
			log.info("starting date formatting: {}",searchTicket.getTicketId());
	        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("EEE MMM dd HH:mm:ss z yyyy");

	        // Parse the input timestamp string to ZonedDateTime
	        ZonedDateTime istDateTime = ZonedDateTime.parse(searchTicket.getRequestDate().toString(), inputFormatter);
			log.info("starting ZonedDateTime date formatting: {}",searchTicket.getTicketId());
	        
			int year = istDateTime.getYear();
	        int month = istDateTime.getMonthValue();
	        int day = istDateTime.getDayOfMonth();
	        int hour = istDateTime.getHour();
	        int minute = istDateTime.getMinute();
	        int second = istDateTime.getSecond();
	        int millisecond = istDateTime.getNano() / 1_000_000; // Convert nanoseconds to milliseconds

	        // Format the output string manually
	        String outputTimestamp = String.format("%04d-%02d-%02dT%02d:%02d:%02d.%03d+0000", year, month, day, hour, minute, second, millisecond);

			log.info("ending date formatting: {}",searchTicket.getTicketId());

			searchTicket.setRequestDate(outputTimestamp);
			log.info("date set: {}, time : {}",searchTicket.getTicketId(),outputTimestamp);
		} catch (Exception e) {
			log.info("exception in : {}",e.getMessage());
		}

	}
	
}
