package com.finnomo.mw.ticketmgt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.finnomo.mw.ticketmgt.dto.SearchUserTicketDTO;
import com.finnomo.mw.ticketmgt.utility.WebClientUtility;
import static com.finnomo.mw.ticketmgt.constants.APIConstants.SEARCH_TICKET;
import static com.finnomo.mw.ticketmgt.constants.APIConstants.TICKET;
import static com.finnomo.mw.ticketmgt.constants.APIConstants.VIEW;
import static com.finnomo.mw.ticketmgt.constants.APIConstants.SERVICE;

import java.util.Map;

@RestController
public class Ticket {

	@Autowired
	private WebClientUtility webClientUtility;
	
	@PostMapping(value = SERVICE + TICKET + SEARCH_TICKET)
	public ResponseEntity<Object> searchUserTicket(@RequestBody SearchUserTicketDTO searchUserTicketEntity,@RequestParam Map<String, String> urlParams) {
		String url = SEARCH_TICKET;
		return webClientUtility.searchTicket(url, searchUserTicketEntity,urlParams);
	}
	
	@GetMapping(value = SERVICE + TICKET + VIEW)
	public ResponseEntity<Object> viewTicket(@PathVariable("ticketId") Long ticketId) {
		String url = VIEW;
		return webClientUtility.viewTicket(url,ticketId);
	}
}
