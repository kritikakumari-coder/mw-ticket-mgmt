package com.finnomo.mw.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.enums.TransactionType;

@Service
public class UserBasedMessageService {

	@Autowired
	MessageService messageService;

	public String getUserTxnType(TransactionType transactionType) {
		String mapping = "";
		switch (transactionType) {
		case ATM_CASHIN:
		case ATM_CASHIN_REVERSAL:
			mapping = messageService.getMessage(ResponseCodeConstants.ATM_CASHIN_CODE);
			break;
		case ATM_CASHOUT:
		case ATM_CASHOUT_REVERSAL:
			mapping = messageService.getMessage(ResponseCodeConstants.ATM_CASHOUT_CODE);
			break;
		default:
			break;
		}

		return mapping;
	}

}