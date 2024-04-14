package com.finnomo.mw.service.impl;


import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.service.TicketRequest;

@Service
public class ManualRegistration implements TicketRequest{
	
	@Autowired
	ResponseDTOBuilder responseDTOBuilder;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
	}

	@Override
	public String getAgentModule() {
		// TODO Auto-generated method stub
		return "view_and_approve_customer_kyc_requests_tickets";
	}

}
