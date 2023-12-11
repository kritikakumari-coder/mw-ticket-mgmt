package com.finnomo.mw.service;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.ResponseEntity;

import com.finnomo.mw.dto.SearchUserTicketDTO;

public interface SearchTicketService {

	ResponseEntity<Object> searchTicket(HttpServletRequest request, String url, SearchUserTicketDTO data,
			Map<String, String> urlParams);

}
