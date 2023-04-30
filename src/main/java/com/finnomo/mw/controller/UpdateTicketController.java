package com.finnomo.mw.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finnomo.mw.constants.APIConstants;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.service.UpdateTicketService;
import com.finnomo.mw.service.impl.ClaimAccountServiceRequest;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequestMapping(APIConstants.API_VERSIONING + APIConstants.TICKET + APIConstants.UPDATE)
public class UpdateTicketController {

	@Autowired
	private UpdateTicketService updateTicketService;

	@Autowired
	private ClaimAccountServiceRequest claimAccountServiceRequest;

	@PostMapping
	public ResponseEntity<ResponseDTO> updateTicket(HttpServletRequest request,
			@RequestBody AgentActionDto agentActionDto) {
		log.info("updateTicket() started with request: {}", agentActionDto);
		ResponseDTO responseDTO = updateTicketService.updateTicket(request, agentActionDto);
		log.info("updateTicket() completed with request: {}", responseDTO);
		return new ResponseEntity<>(responseDTO, HttpStatus.OK);
	}

	@PostMapping("/xyz")
	public ResponseEntity<ResponseDTO> xyz(HttpServletRequest request) {
		log.info("updateTicket() started with request: {}");
		ResponseDTO responseDTO = claimAccountServiceRequest.xyz();
		log.info("updateTicket() completed with request: {}", responseDTO);
		return new ResponseEntity<>(responseDTO, HttpStatus.OK);
	}

}
