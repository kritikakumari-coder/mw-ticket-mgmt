package com.finnomo.mw.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.finnomo.mw.dto.UserTicketEntity;
import com.finnomo.mw.enums.BORequestType;
import com.finnomo.mw.service.CommissionSettlementDetails;
import com.finnomo.mw.service.SearchTicketAdditionalDetails;

@Component
public class SearchTicketFactory {

	@Autowired
	private QCBRejectedAdditionalDetails qcbAditionalDetails;
	
	@Autowired
	private CommissionSettlementDetails commissionSettlementDetails;

	SearchTicketAdditionalDetails getInstance(UserTicketEntity userTicketEntity) {
		BORequestType ticketCategory = BORequestType.valueOf(userTicketEntity.getTicketCategory().toUpperCase());
		SearchTicketAdditionalDetails searchTicket = null;
		switch (ticketCategory) {
			case DEREGISTRATION:
			case CUSTOMER_UPDATION:
			case QCB_CLAIM_ACCOUNT:
			case QCB_DELINK_ACCOUNT:
			case STORE_CREATION:
			case STORE_DELETION:
			case STORE_UPDATION:
			case RESUBMIT_KYC:
				searchTicket = qcbAditionalDetails;
				break;
			case COMMISSION_SETTLEMENT:	
				searchTicket = commissionSettlementDetails;
			default:
				break;
		}
		return searchTicket;
	}
}
