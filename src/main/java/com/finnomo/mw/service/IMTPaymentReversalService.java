package com.finnomo.mw.service;

import javax.servlet.http.HttpServletRequest;

import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ReversalDto;

public interface IMTPaymentReversalService {
	public ResponseDTO reversalTxn(HttpServletRequest request, ReversalDto reversalDto);
}
