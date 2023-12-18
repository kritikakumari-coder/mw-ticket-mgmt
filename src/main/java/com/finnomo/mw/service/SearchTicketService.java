package com.finnomo.mw.service;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.SearchUserTicketDTO;

public interface SearchTicketService {

	ResponseDTO searchTicket(HttpServletRequest request, String url, SearchUserTicketDTO data,
			Map<String, String> urlParams);

}
