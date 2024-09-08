package com.finnomo.mw.service;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.core.model.CommissionSettlementHistory;
import com.finnomo.mw.core.repo.CommissionSettlementHistoryRepository;
import com.finnomo.mw.dto.UserTicketEntity;
import com.finnomo.mw.utility.One97PayWalletWebEncription;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CommissionSettlementDetails implements SearchTicketAdditionalDetails {

	@Autowired
	private CommissionSettlementHistoryRepository commissionSettlementHistoryRepository;

	@Autowired
	private ObjectMapper mapper;

	@Override
	public void getAdditionalDetails(UserTicketEntity userTicketEntity) {
		CommissionSettlementHistory commissionSettlementHistory = null;
		try {
			log.info("Fetching settlement record for ticket id : {}", userTicketEntity.getTicketId());
			if (userTicketEntity.getTicketId() != null) {
				commissionSettlementHistory = commissionSettlementHistoryRepository
						.findByTicketId(userTicketEntity.getTicketId().toString());
				log.info("Settlement record for ticket id : {}", userTicketEntity.getTicketId());
				userTicketEntity.setTicketData(
						One97PayWalletWebEncription.encrypt(mapper.writeValueAsString(commissionSettlementHistory)));
			}
		} catch (Exception e) {
			log.error("Exception occured while fetching Pending timedout Settlement record {}",
					ExceptionUtils.getStackTrace(e));
		}
	}
}
