package com.finnomo.mw.factory;

import org.apache.commons.lang3.EnumUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.core.model.AgentLevelData.BORequestType;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.service.impl.ResubmitKycTicketRequest;
import com.finnomo.mw.service.impl.UpdateKycTicketRequest;

@Service
public class TicketRequestFactory {

	@Autowired
	private UpdateKycTicketRequest updateKycTicketRequest;

	@Autowired
	private ResubmitKycTicketRequest resubmitKycTicketRequest;

	public TicketRequest getInstance(String ticketCategory) {
		BORequestType requestType = EnumUtils.getEnum(BORequestType.class, ticketCategory);
		TicketRequest ticketRequest = null;
		switch (requestType) {
		case UPDATE_KYC:
			ticketRequest = updateKycTicketRequest;
			break;
		case RESUBMIT_KYC:
			ticketRequest = resubmitKycTicketRequest;
			break;
		default:
			break;
		}
		return ticketRequest;
	}

}
