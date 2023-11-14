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
import com.finnomo.mw.dto.AtmTxnDisputeDTO;
import com.finnomo.mw.dto.MerchantTransferDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ReversalDto;
import com.finnomo.mw.dto.TransactionIdDto;
import com.finnomo.mw.service.TransactionTicketService;

import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;

/**
 * @author sagar.kalra
 */

@RestController
@RequestMapping(APIConstants.API_VERSIONING + APIConstants.CREATE + APIConstants.TICKET)
@Slf4j
public class CreateTicketController {

	@Autowired
	private TransactionTicketService transactionTicketService;

	@PostMapping(APIConstants.REFUND)
	@Operation(summary = "This API is used to take any create Refund Ticket ", description = "taking L1 action if agent is maker: taking L2 action if agent is checker")
	public ResponseEntity<ResponseDTO> createRefundTicket(HttpServletRequest request,
			@RequestBody @Valid ReversalDto reversalDto) {
		log.info("createRefundTicket() started with request: {}", reversalDto);
		ResponseDTO responseDTO = transactionTicketService.createRefundTicket(request, reversalDto);
		log.info("createRefundTicket() completed with request: {}", responseDTO);
		return new ResponseEntity<>(responseDTO, HttpStatus.OK);
	}

	@PostMapping(APIConstants.ATM_DISPUTE)
	@Operation(summary = "This API is used to take any create Refund Ticket for ATM dispute", description = "taking L1 action if agent is maker: taking L2 action if agent is checker")
	public ResponseEntity<ResponseDTO> createAtmDisputeRefundTicket(HttpServletRequest request,
			@RequestBody @Valid AtmTxnDisputeDTO atmTxnDisputeDTO) {
		log.info("createATMRefundTicket() started with request: {}", atmTxnDisputeDTO);
		ResponseDTO responseDTO = transactionTicketService.createATMRefundTicket(request, atmTxnDisputeDTO);
		log.info("createATMRefundTicket() completed with request: {}", responseDTO);
		return new ResponseEntity<>(responseDTO, HttpStatus.OK);
	}

	@PostMapping(APIConstants.COMPLETION)
	@Operation(summary = "This API is used to take any create Completion Ticket ", description = "taking L1 action if agent is maker: taking L2 action if agent is checker")
	public ResponseEntity<ResponseDTO> createCompletionTicket(HttpServletRequest request,
			@RequestBody @Valid TransactionIdDto transactionIdDto) {
		log.info("createCompletionTicket() started with request: {}", transactionIdDto);
		ResponseDTO responseDTO = transactionTicketService.createCompletionTicket(request, transactionIdDto);
		log.info("createCompletionTicket() completed with request: {}", responseDTO);
		return new ResponseEntity<>(responseDTO, HttpStatus.OK);
	}

	@PostMapping(APIConstants.M2M)
	public ResponseDTO createM2MTicket(HttpServletRequest request, @RequestBody MerchantTransferDTO m2mDto) {
		log.info("create M2M-ticket initiation");
		return transactionTicketService.createM2MTicket(request, m2mDto);
	}

}
