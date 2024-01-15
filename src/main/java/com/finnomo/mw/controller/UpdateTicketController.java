package com.finnomo.mw.controller;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finnomo.mw.constants.APIConstants;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.BulkAgentActionDto;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.RevertTicketDTO;
import com.finnomo.mw.dto.UpdateTicketDetailsDto;
import com.finnomo.mw.service.UpdateTicketService;

import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequestMapping(APIConstants.API_VERSIONING + APIConstants.TICKET + APIConstants.UPDATE)
public class UpdateTicketController {

	@Autowired
	private UpdateTicketService updateTicketService;

	@PostMapping
	@Operation(summary = "This API is used to take any action on any ticket as per the agent role", description = "taking L1 action if agent is maker: taking L2 action if agent is checker")
	public ResponseEntity<ResponseDTO> updateTicket(HttpServletRequest request,
			@RequestBody @Valid AgentActionDto agentActionDto) {
		log.info("updateTicket() started with request: {}", agentActionDto);
		ResponseDTO responseDTO = updateTicketService.updateTicket(request, agentActionDto);
		log.info("updateTicket() completed with request: {}", responseDTO);
		return new ResponseEntity<>(responseDTO, HttpStatus.OK);
	}

	@PostMapping(value = APIConstants.DETAILS)
	@Operation(summary = "This API is used to update Ticket details ", description = "updating ticket details")
	public ResponseEntity<ResponseDTO> updateTicket(HttpServletRequest request,
			@RequestBody UpdateTicketDetailsDto updateTicketDetailsDto) {
		log.info("updateTicketDetails() started with request: {}", updateTicketDetailsDto);
		ResponseDTO responseDTO = updateTicketService.updateTicketDetails(request, updateTicketDetailsDto);
		log.info("updateTicketDetails() completed with request: {}", responseDTO);
		return new ResponseEntity<>(responseDTO, HttpStatus.OK);
	}

	@PostMapping(value = APIConstants.BULK)
	@Operation(summary = "This API is used to take action on list of tickets")
	public ResponseEntity<ResponseDTO> updateBulkTicket(HttpServletRequest request,
			@RequestBody BulkAgentActionDto bulkAgentActionDto) {
		log.info("updateBulkTicket() started with request: {}", bulkAgentActionDto);
		ResponseDTO responseDTO = updateTicketService.updateBulkTicket(request, bulkAgentActionDto);
		log.info("updateBulkTicket() completed with request: {}", responseDTO);
		return new ResponseEntity<>(responseDTO, HttpStatus.OK);
	}
	
	@PostMapping(value = APIConstants.REVERT)
	@Operation(summary = "This API is used to take action on list of tickets")
	public ResponseEntity<ResponseDTO> updateRevertTicket(HttpServletRequest request,
			@RequestBody RevertTicketDTO bulkAgentActionDto) {
		log.info("updateBulkTicket() started with request: {}", bulkAgentActionDto);
		ResponseDTO responseDTO = updateTicketService.updateRevertTicket(request, bulkAgentActionDto);
		log.info("updateBulkTicket() completed with request: {}", responseDTO);
		return new ResponseEntity<>(responseDTO, HttpStatus.OK);
	}

}
