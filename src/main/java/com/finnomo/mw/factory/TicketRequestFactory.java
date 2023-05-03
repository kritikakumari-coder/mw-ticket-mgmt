package com.finnomo.mw.factory;

import org.apache.commons.lang3.EnumUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.core.model.AgentLevelData.BORequestType;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.service.impl.ClaimAccountServiceRequest;
import com.finnomo.mw.service.impl.DelinkAccountServiceRequest;
import com.finnomo.mw.service.impl.DeregisterTicketRequest;
import com.finnomo.mw.service.impl.OrgResubmitKycTicketRequest;
import com.finnomo.mw.service.impl.RegistrationTicketRequest;
import com.finnomo.mw.service.impl.ResubmitKycTicketRequest;
import com.finnomo.mw.service.impl.UpdateKycTicketRequest;

@Service
public class TicketRequestFactory {

	@Autowired
	private UpdateKycTicketRequest updateKycTicketRequest;

	@Autowired
	private ResubmitKycTicketRequest resubmitKycTicketRequest;

	@Autowired
	private RegistrationTicketRequest registrationTicketRequest;

	@Autowired
	private OrgResubmitKycTicketRequest orgResubmitKycTicketRequest;

	@Autowired
	private DeregisterTicketRequest deregisterTicketRequest;
	@Autowired
	private ClaimAccountServiceRequest claimAccountServiceRequest;
	@Autowired
	private DelinkAccountServiceRequest delinkAccountServiceRequest;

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
		case REGISTRATION:
		case REGISTRATION_BO:
			ticketRequest  =  registrationTicketRequest;
			break;
		case RESUBMIT_ORG_KYC:
			ticketRequest = orgResubmitKycTicketRequest;
			break;
		case DEREGISTRATION:
			ticketRequest = deregisterTicketRequest;
			break;
		case CLAIM_ACCOUNT:
			ticketRequest = claimAccountServiceRequest;
			break;
		case QUESTION_ANSWER:
			ticketRequest = delinkAccountServiceRequest;
			break;
		default:
			break;
		}
		return ticketRequest;
	}

}
