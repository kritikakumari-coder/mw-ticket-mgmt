package com.finnomo.mw.service.impl;

import org.springframework.stereotype.Component;

import com.finnomo.mw.dto.UserTicketEntity;
import com.finnomo.mw.service.SearchTicketAdditionalDetails;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class QCBRejectedAdditionalDetails implements SearchTicketAdditionalDetails{

	@Override
	public void getAdditionalDetails(UserTicketEntity userTicketEntity) {
		log.info("Fetching additional details for qcb rejected tickets");
	}

}
