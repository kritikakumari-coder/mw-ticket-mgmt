package com.finnomo.mw.service;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import com.finnomo.mw.dto.AtmTxnDisputeDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ReversalDto;
import com.finnomo.mw.dto.TransactionIdDto;

/**
 * @author sagar.kalra
 */

public interface TransactionTicketService {

	ResponseDTO createRefundTicket(HttpServletRequest request, ReversalDto reversalDto);

	ResponseDTO createCompletionTicket(HttpServletRequest request, @Valid TransactionIdDto transactionIdDto);
	
	ResponseDTO createATMRefundTicket(HttpServletRequest request, AtmTxnDisputeDTO atmTxnDisputeDTO);

}
