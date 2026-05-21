package com.finnomo.mw.factory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.enums.BORequestType;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.service.impl.AddMoneyViaVibanServiceImpl;
import com.finnomo.mw.service.impl.AmlUpdateTicketRequest;
import com.finnomo.mw.service.impl.AtmCommissionPostingTicketRequest;
import com.finnomo.mw.service.impl.AtnResolutionTicketRequest;
import com.finnomo.mw.service.impl.AuthorizationReversalImpl;
import com.finnomo.mw.service.impl.B2BMoneyMovementServiceImpl;
import com.finnomo.mw.service.impl.BulkReKycTicketRequest;
import com.finnomo.mw.service.impl.CardCollectionImpl;
import com.finnomo.mw.service.impl.Cashback;
import com.finnomo.mw.service.impl.CashinATM;
import com.finnomo.mw.service.impl.CashoutAtm;
import com.finnomo.mw.service.impl.ClaimAccountServiceRequest;
import com.finnomo.mw.service.impl.CommissionSettlementImpl;
import com.finnomo.mw.service.impl.CompletionTicketRequest;
import com.finnomo.mw.service.impl.CustIbanTicketRequest;
import com.finnomo.mw.service.impl.DelinkAccountServiceRequest;
import com.finnomo.mw.service.impl.DeregisterTicketRequest;
import com.finnomo.mw.service.impl.DormancyResubmitTicketRequest;
import com.finnomo.mw.service.impl.DormantKycTicketRequest;
import com.finnomo.mw.service.impl.ExpiredAtnTicketRequest;
import com.finnomo.mw.service.impl.ExtendCashback;
import com.finnomo.mw.service.impl.IncorrectIbanTicketRequest;
import com.finnomo.mw.service.impl.ManualAdjustment;
import com.finnomo.mw.service.impl.ManualKycTicketRequest;
import com.finnomo.mw.service.impl.ManualRegistration;
import com.finnomo.mw.service.impl.MerchantCRExpiryUpdateTicketRequest;
import com.finnomo.mw.service.impl.MerchantFunctionalityTicketRequest;
import com.finnomo.mw.service.impl.MerchantUpgradeTicketRequest;
import com.finnomo.mw.service.impl.OffusSettlementATN;
import com.finnomo.mw.service.impl.OffusSettlementCBQ;
import com.finnomo.mw.service.impl.OffusSettlementMismatch;
import com.finnomo.mw.service.impl.OrgDormantResubmitKycTicketRequest;
import com.finnomo.mw.service.impl.OrgIbanTicketRequest;
import com.finnomo.mw.service.impl.OrgKycTicketRequest;
import com.finnomo.mw.service.impl.OrgResubmitKycTicketRequest;
import com.finnomo.mw.service.impl.P2PInwardTransferReversalService;
import com.finnomo.mw.service.impl.PartnerSettlementRate;
import com.finnomo.mw.service.impl.PeriodicRejectTransferServiceImpl;
import com.finnomo.mw.service.impl.QcbTechTicketRequest;
import com.finnomo.mw.service.impl.ReKycTicketRequest;
import com.finnomo.mw.service.impl.RefundTicketRequest;
import com.finnomo.mw.service.impl.RegistrationTicketRequest;
import com.finnomo.mw.service.impl.ReleaseTicketRequest;
import com.finnomo.mw.service.impl.RemoveConsentServiceImpl;
import com.finnomo.mw.service.impl.ResetPasswordRequestService;
import com.finnomo.mw.service.impl.ResubmitKycTicketRequest;
import com.finnomo.mw.service.impl.SalaryReversal;
import com.finnomo.mw.service.impl.SsmCustomerCashinReversal;
import com.finnomo.mw.service.impl.UntrustedOnlineVerificationTicketRequest;
import com.finnomo.mw.service.impl.UpdateKycTicketRequest;
import com.finnomo.mw.service.impl.UpdateOrgBankTicketRequest;
import com.finnomo.mw.service.impl.UpdateOrgDetailTicketRequest;
import com.finnomo.mw.service.impl.UpdateWpsConsentTicketRequest;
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
	private AtmCommissionPostingTicketRequest atmCommissionPostingTicketRequest;

	@Autowired
	private UpdateOrgBankTicketRequest updateOrgBankTicketRequest;

	@Autowired
	private MerchantFunctionalityTicketRequest merchantFunctionalityTicketRequest;

	@Autowired
	private UpgradeAccountServiceRequest upgradeAccountServiceRequest;
	@Autowired
	private ClaimAccountServiceRequest claimAccountServiceRequest;
	@Autowired
	private DelinkAccountServiceRequest delinkAccountServiceRequest;
	@Autowired
	private OrgKycTicketRequest orgKycTicketRequest;
	@Autowired
	private AmlUpdateTicketRequest amlUpdateTicketRequest;
	@Autowired
	private B2BMoneyMovementServiceImpl b2bMoneyMovementServiceImpl;
	@Autowired
	private CompletionTicketRequest completionTicketRequest;

	@Autowired
	private MerchantUpgradeTicketRequest merchantUpgradeTicketRequest;
	@Autowired
	private CashinATM cashInATM;
	@Autowired
	private CashoutAtm cashOutATM;
	@Autowired
	private SalaryReversal salaryReversal;
	@Autowired
	private SsmCustomerCashinReversal ssmCustomerCashinReversal;
	@Autowired
	private RefundTicketRequest refund;
	@Autowired
	private ExtendCashback extendCashback;
	@Autowired
	private Cashback cashback;
	@Autowired
	private ResetPasswordRequestService resetPassword;
	@Autowired
	private ManualRegistration manualRegistration;
	@Autowired
	private QcbTechTicketRequest qcbTechTicketRequest;
	@Autowired
	private MerchantCRExpiryUpdateTicketRequest merCrExpiryUpdateTicketRequest;
	@Autowired
	private P2PInwardTransferReversalService p2pInwardTransferReversal;
	@Autowired
	private RemoveConsentServiceImpl removeConsentServiceImpl;
	@Autowired
	private ManualAdjustment manualAdjustment;
	@Autowired
	private ReleaseTicketRequest releaseTicketRequest;
	@Autowired
	private OffusSettlementCBQ offusSettlementCBQ;
	@Autowired
	private OffusSettlementATN offusSettlementATN;
	@Autowired
	private OffusSettlementMismatch offusSettlementMismatch;
	@Autowired
	private AddMoneyViaVibanServiceImpl addMoneyViaVibanServiceImpl;

	@Autowired
	private PeriodicRejectTransferServiceImpl periodicRejectTransferServiceImpl;
	@Autowired
	private CommissionSettlementImpl commissionSettlementImpl;
	@Autowired
	private AuthorizationReversalImpl authReversalImpl;
	@Autowired
	private CardCollectionImpl cardCollectionImpl;
	@Autowired
	private UntrustedOnlineVerificationTicketRequest untrustedOnlineVerificationTicketRequest;
	@Autowired
	private BulkReKycTicketRequest bulkReKycTicketRequest;
	@Autowired
	private ReKycTicketRequest reKycTicketRequest;
	@Autowired
	private UpdateWpsConsentTicketRequest updateWpsConsentTicketRequest;
	@Autowired
	private ManualKycTicketRequest manualKycTicketRequest;
	@Autowired
	private AtnResolutionTicketRequest atnResolutionTicketRequest;
	@Autowired
	private PartnerSettlementRate partnerSettlementRate;
	@Autowired
	private CustIbanTicketRequest custIbanTicketRequest;
	@Autowired
	private OrgIbanTicketRequest orgIbanTicketRequest;
	@Autowired
	private IncorrectIbanTicketRequest incorrectIbanTicketRequest;
	@Autowired
	private ExpiredAtnTicketRequest processExpiredAtnTicketRequest;
	@Autowired
	private DormantKycTicketRequest dormantKycTicketRequest;
	@Autowired
	private DormancyResubmitTicketRequest dormancyResubmitTicketRequest;
	@Autowired
	private OrgDormantResubmitKycTicketRequest dormatResubmitKycTicketRequest;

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
			case ORGANIZATION_UPDATE:
				ticketRequest = updateOrgDetailTicketRequest;
				break;
			case ORGANIZATION_BANK_ACCOUNT_UPDATE:
				ticketRequest = updateOrgBankTicketRequest;
				break;
			case MERCHANT_FUNCTIONALITY_MODIFICATION:
				ticketRequest = merchantFunctionalityTicketRequest;
				break;
			case MERCHANT_UPGRADE:
				ticketRequest = merchantUpgradeTicketRequest;
				break;
			case MERCHANT_CR_EXPIRY_UPDATE:
				ticketRequest = merCrExpiryUpdateTicketRequest;
				break;
			case DORMANCY_RESUBMIT_ORG:
            ticketRequest = dormatResubmitKycTicketRequest;
            break;
			case FRAUD_LOCK:
			case FRAUD_UNLOCK:
			case TRANSACTION_LOCK:
			case TRANSACTION_UNLOCK:
			case TRANSACTION_AND_PROFILE_LOCK:
			case TRANSACTION_AND_PROFILE_UNLOCK:
			case PERMANENT_BLACKLIST:
			case ACTIVE:
			case DORMAT_UNLOCK:
			case PERMANENT_LOCK:
			case PERMANENT_UNLOCK:
			case ORG_FRAUD_LOCK:
			case ORG_FRAUD_UNLOCK:
			case ORG_TRANSACTION_LOCK:
			case ORG_TRANSACTION_UNLOCK:
			case ORG_TRANSACTION_AND_PROFILE_LOCK:
			case ORG_TRANSACTION_AND_PROFILE_UNLOCK:
			case ORG_PERMANENT_BLACKLIST:
			case ORG_ACTIVE:
			case ORG_DORMAT_UNLOCK:
			case ORG_PERMANENT_LOCK:
			case ORG_PERMANENT_UNLOCK:
			case TEMP_UNLOCK:
				ticketRequest = upgradeAccountServiceRequest;
				break;
			case CLAIM_ACCOUNT:
				ticketRequest = claimAccountServiceRequest;
				break;
			case DELINK_ACCOUNT:
				ticketRequest = delinkAccountServiceRequest;
				break;
			case ORG_KYC:
				ticketRequest = orgKycTicketRequest;
				break;
			case AML_PENDING_FOR_CUSTOMER_ON_BOARD:
			case AML_PENDING_FOR_ORGANIZATION_ON_BOARD:
			case AML_PENDING_FOR_BENEFICIARY_ON_BOARD:
				ticketRequest = amlUpdateTicketRequest;
				break;
			case B2B_MONEY_MOVEMENT:
				ticketRequest = b2bMoneyMovementServiceImpl;
				break;
			case CASHOUT_ATM:
				ticketRequest = cashOutATM;
				break;
			case CASHIN_ATM:
				ticketRequest = cashInATM;
				break;
			case NO_COMMISSION_POSTING:
				ticketRequest = atmCommissionPostingTicketRequest;
				break;
			case QPAY_TXN_REVERSAL:
			case SALARY_REVERSAL:
				ticketRequest = salaryReversal;
				break;
			case SSM_CUSTOMER_CASHIN_REVERSAL:
				ticketRequest = ssmCustomerCashinReversal;
				break;
			case REFUND:
				ticketRequest = refund;
				break;
			case EXTEND_CASHBACK:
				ticketRequest = extendCashback;
				break;
			case CASHBACK:
				ticketRequest = cashback;
				break;
			case RESET_PASSWORD:
				ticketRequest = resetPassword;
				break;
			case COMPLETION:
				ticketRequest = completionTicketRequest;
				break;
			case MANUAL_REGISTRATION:
				ticketRequest = manualRegistration;
				break;
			case QCB_TECH_TICKET:
				ticketRequest = qcbTechTicketRequest;
				break;
			case P2P_INWARD_REVERSAL:
				ticketRequest = p2pInwardTransferReversal;
				break;
			case PERIODIC_REJECTED_TRANSFER:
			case AML_REJECT_TRANSACTION:
				ticketRequest = periodicRejectTransferServiceImpl;
				break;
			case WPS_CONSENT_REMOVAL:
				ticketRequest = removeConsentServiceImpl;
				break;
			case MANUAL_ADJUSTMENT:
				ticketRequest = manualAdjustment;
				break;
			case WPS_AMOUNT_RELEASE:
				ticketRequest = releaseTicketRequest;
				break;
			case NO_SETTLEMENT_FILE_CBQ:
				ticketRequest = offusSettlementCBQ;
				break;
			case NO_SETTLEMENT_FILE_VFQ:
				ticketRequest = offusSettlementCBQ;
				break;
			case NO_ATN:
				ticketRequest = offusSettlementATN;
				break;
			case MISMATCH:
				ticketRequest = offusSettlementMismatch;
				break;
			case ADD_MONEY_VIBAN_REFUND:
				ticketRequest = addMoneyViaVibanServiceImpl;
				break;
			case COMMISSION_SETTLEMENT:
				ticketRequest = commissionSettlementImpl;
				break;
			case CARD_AUTHORIZATION_REVERSAL:
				ticketRequest = authReversalImpl;
				break;
			case CARD_COLLECTION:
				ticketRequest = cardCollectionImpl;
				break;
			case UNTRUSTED_ONLINE_VERIFICATION:
				ticketRequest = untrustedOnlineVerificationTicketRequest;
				break;
			case BULK_REKYC:
				ticketRequest = bulkReKycTicketRequest;
				break;
			case RE_KYC:
				ticketRequest = reKycTicketRequest;
				break;
			case MANUAL_KYC:
				ticketRequest = manualKycTicketRequest;
				break;
			case ADD_MONEY_CONDITION_RESOLUTION:
				ticketRequest = atnResolutionTicketRequest;
				break;
			case PARTNER_SETTLEMENT_RATE:
				ticketRequest = partnerSettlementRate;
				break;
			case CUST_IBAN_ALLOCATION:
				ticketRequest = custIbanTicketRequest;
				break;
			case ORG_IBAN_ALLOCATION:
				ticketRequest = orgIbanTicketRequest;
				break;
			case UPDATE_WPS_CONSENT:
				ticketRequest = updateWpsConsentTicketRequest;
				break;
			case INCORRECT_IBAN:
				ticketRequest = incorrectIbanTicketRequest;
				break;
			case EXPIRED_ATN:
				ticketRequest = processExpiredAtnTicketRequest;
				break;
			case DORMANCY_REACTIVATION:
			case DORMANCY_PARTIAL_REACTIVATION:
				ticketRequest = dormantKycTicketRequest;
				break;
			case DORMANCY_RESUBMIT:
				ticketRequest = dormancyResubmitTicketRequest;
				break;
			default:
				break;
		}
		return ticketRequest;
	}

}
