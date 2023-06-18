package com.finnomo.mw.controller;

import static com.finnomo.mw.constants.APIConstants.API_VERSIONING;
import static com.finnomo.mw.constants.APIConstants.SEARCH_TICKET;
import static com.finnomo.mw.constants.APIConstants.SERVICE;
import static com.finnomo.mw.constants.APIConstants.TICKET;
import static com.finnomo.mw.constants.APIConstants.VIEW;
import static com.finnomo.mw.constants.APIConstants.VIEW_ALL_CIST;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.dto.SearchUserTicketDTO;
import com.finnomo.mw.dto.ViewTicketCategoryDto;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.WebClientUtility;

import io.swagger.v3.oas.annotations.Operation;

@RestController
public class TicketController {

	@Autowired
	private WebClientUtility webClientUtility;

	@PostMapping(value = SERVICE + TICKET + SEARCH_TICKET)
	@Operation(summary = "This API is used to search Tickets from the system with a Search Ticket Filter")
	public ResponseEntity<Object> searchUserTicket(@RequestBody SearchUserTicketDTO searchUserTicketEntity,
			@RequestParam Map<String, String> urlParams) {
		String url = SEARCH_TICKET;
		return webClientUtility.searchTicket(url, searchUserTicketEntity, urlParams);
	}

	@GetMapping(value = SERVICE + TICKET + VIEW)
	@Operation(summary = "This API is used to search a single Ticket from the system based on the ticket Id")
	public ResponseEntity<Object> viewTicket(@PathVariable("ticketId") Long ticketId) {
		String url = VIEW;
		return webClientUtility.viewTicket(url, ticketId);
	}

	@GetMapping(value = API_VERSIONING + VIEW_ALL_CIST)
	@Operation(summary = "This API is used to view all categories")
	public ResponseEntity<Object> viewTicket(HttpServletRequest request) {
		String language = Utility.getFullLanguage(request);
		ViewTicketCategoryDto viewTicketCategoryDto = ViewTicketCategoryDto.builder().language(language)
				.categoryType(ApplicationConstants.CUSTOMER).build();

		return webClientUtility.getAllTicketCategoryInfo(viewTicketCategoryDto);
	}
}
