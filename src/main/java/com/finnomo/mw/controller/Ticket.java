package com.finnomo.mw.controller;

import static com.finnomo.mw.constants.APIConstants.SEARCH_TICKET;
import static com.finnomo.mw.constants.APIConstants.SERVICE;
import static com.finnomo.mw.constants.APIConstants.TICKET;
import static com.finnomo.mw.constants.APIConstants.VIEW;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.SearchUserTicketDTO;
import com.finnomo.mw.utility.WebClientUtility;

@RestController
public class Ticket {

	@Autowired
	private WebClientUtility webClientUtility;

	@PostMapping(value = SERVICE + TICKET + SEARCH_TICKET)
	public ResponseEntity<Object> searchUserTicket(@RequestBody SearchUserTicketDTO searchUserTicketEntity,
			@RequestParam Map<String, String> urlParams) {
		String url = SEARCH_TICKET;
		ResponseEntity<Object> response = webClientUtility.searchTicket(url, searchUserTicketEntity, urlParams);
		return response;
	}

	@GetMapping(value = SERVICE + TICKET + VIEW)
	public ResponseEntity<Object> viewTicket(@PathVariable("ticketId") Long ticketId) {
		String url = VIEW;
		return webClientUtility.viewTicket(url, ticketId);
	}
}
