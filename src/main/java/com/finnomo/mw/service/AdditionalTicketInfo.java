package com.finnomo.mw.service;

import java.util.List;

import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.dto.SearchUserTicketDTO;
import com.finnomo.mw.dto.UserTicketEntity;

public interface AdditionalTicketInfo {

	void getQcbRequestResponseDetails(UserTicketEntity ticket);

	void fetchStoreData(CustomerProfile customerProfile, UserTicketEntity ticket);

	void updateAgentTypeBasedTicket(List<UserTicketEntity> userTicket, SearchUserTicketDTO data);

	void getTransactionDetails(UserTicketEntity ticket);

	void getCustomerWalletDetails(UserTicketEntity ticket);

}
