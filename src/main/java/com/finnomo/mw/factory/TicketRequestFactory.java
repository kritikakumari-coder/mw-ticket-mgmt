package com.finnomo.mw.factory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.core.model.AgentLevelData.BORequestType;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.service.impl.ClaimAccountServiceRequest;
import com.finnomo.mw.service.impl.DelinkAccountServiceRequest;
import com.finnomo.mw.service.impl.DeregisterTicketRequest;
import com.finnomo.mw.service.impl.MerchantUpgradeTicketRequest;
import com.finnomo.mw.service.impl.OrgKycTicketRequest;
import com.finnomo.mw.service.impl.OrgResubmitKycTicketRequest;
import com.finnomo.mw.service.impl.RegistrationTicketRequest;
import com.finnomo.mw.service.impl.ResubmitKycTicketRequest;
import com.finnomo.mw.service.impl.UpdateKycTicketRequest;
import com.finnomo.mw.service.impl.UpdateOrgBankTicketRequest;
import com.finnomo.mw.service.impl.UpdateOrgDetailTicketRequest;
import com.finnomo.mw.service.impl.UpdateOrgFunctionalityTicketRequest;
import com.finnomo.mw.service.impl.UpgradeAccountServiceRequest;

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
	private UpdateOrgDetailTicketRequest updateOrgDetailTicketRequest;

	@Autowired
	private UpdateOrgBankTicketRequest updateOrgBankTicketRequest;

	@Autowired
	private UpdateOrgFunctionalityTicketRequest updateOrgFunctionalityTicketRequest;

	@Autowired
	private UpgradeAccountServiceRequest upgradeAccountServiceRequest;
	@Autowired
	private ClaimAccountServiceRequest claimAccountServiceRequest;
	@Autowired
	private DelinkAccountServiceRequest delinkAccountServiceRequest;
	@Autowired
	private OrgKycTicketRequest orgKycTicketRequest;

	@Autowired
	private MerchantUpgradeTicketRequest merchantUpgradeTicketRequest;

	public TicketRequest getInstance(BORequestType requestType) {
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
			ticketRequest = registrationTicketRequest;
			break;
		case RESUBMIT_ORG_KYC:
			ticketRequest = orgResubmitKycTicketRequest;
			break;
		case DEREGISTRATION:
			ticketRequest = deregisterTicketRequest;
			break;
		case UPDATE_ORG_DETAIL:
			ticketRequest = updateOrgDetailTicketRequest;
			break;
		case UPDATE_ORG_BANK_ACCOUNT:
			ticketRequest = updateOrgBankTicketRequest;
			break;
		case MERCHANT_FUNCTIONALITY:
			ticketRequest = updateOrgFunctionalityTicketRequest;
			break;
		case MERCHANT_UPGRADE:
			ticketRequest = merchantUpgradeTicketRequest;
			break;
		case FRAUD_LOCK:
			ticketRequest = upgradeAccountServiceRequest;
			break;
		case CLAIM_ACCOUNT:
			ticketRequest = claimAccountServiceRequest;
			break;
		case QUESTION_ANSWER:
			ticketRequest = delinkAccountServiceRequest;
			break;
		case ORG_KYC: 
			ticketRequest= orgKycTicketRequest;
			break;
		default:
			break;
		}
		return ticketRequest;
	}

}
