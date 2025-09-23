package com.finnomo.mw.enums;

public enum TicketCategoryMapping {

    UPDATE_KYC("view_and_approve_customer_kyc_requests_tickets"),
    RESUBMIT_KYC("re_submit_kyc"),
    REGISTRATION("registration"),
    REGISTRATION_BO("registration"),
    RESUBMIT_ORG_KYC("org_resubmit_kyc"),
    DEREGISTRATION("deregistration_reason_management"),
    ORGANIZATION_UPDATE("org_update_profile"),
    ORGANIZATION_BANK_ACCOUNT_UPDATE("org_update_profile"),
    MERCHANT_FUNCTIONALITY_MODIFICATION("org_update_profile"),
    MERCHANT_UPGRADE("view_approve_merchant_functionality"),
    MERCHANT_CR_EXPIRY_UPDATE("org_resubmit_kyc"),
    FRAUD_LOCK("change_account_status"),
    FRAUD_UNLOCK("change_account_status"),
    UPD_TXN_STS_LOCK("change_account_status"),
    UPD_TXN_STS_UNLOCK("change_account_status"),
    UPD_TXN_ACT_STS_LOCK("change_account_status"),
    UPD_TXN_ACT_STS_UNLOCK("change_account_status"),
    PERMANENT_BLACKLIST("change_account_status"),
    ACTIVE("change_account_status"),
    DORMAT_UNLOCK("change_account_status"),
    PERMANENT_LOCK("change_account_status"),
    PERMANENT_UNLOCK("change_account_status"),
    ORG_FRAUD_LOCK("change_account_status"),
    ORG_FRAUD_UNLOCK("change_account_status"),
    ORG_TRANSACTION_LOCK("change_account_status"),
    ORG_TRANSACTION_UNLOCK("change_account_status"),
    ORG_TRANSACTION_AND_PROFILE_LOCK("change_account_status"),
    ORG_TRANSACTION_AND_PROFILE_UNLOCK("change_account_status"),
    ORG_PERMANENT_BLACKLIST("change_account_status"),
    ORG_ACTIVE("change_account_status"),
    ORG_DORMAT_UNLOCK("change_account_status"),
    ORG_PERMANENT_LOCK("change_account_status"),
    ORG_PERMANENT_UNLOCK("change_account_status"),
    CLAIM_ACCOUNT("claim_account"),
    DELINK_ACCOUNT("delink_account"),
    ORG_KYC("org_resubmit_kyc"),
    AML_PENDING_FOR_CUSTOMER_ON_BOARD("aml_tickets"),
    AML_PENDING_FOR_ORGANIZATION_ON_BOARD("aml_tickets"),
    B2B_MONEY_MOVEMENT("b2b_transfer"),
    CASHOUT_ATM("complete_atm_dispute"),
    CASHIN_ATM("complete_atm_dispute"),
    NO_COMMISSION_POSTING("no_commission_posting"),
    SALARY_REVERSAL("reversal_disbursement_initiation"),
    CASHBACK_REVERSAL("reversal_cashback_initiation"),
    SSM_CUSTOMER_CASHIN_REVERSAL("reversal_initiation_for_ssm_cashin"),
    REFUND("reverse_transaction"),
    EXTEND_CASHBACK("add_new_cashback_campaigns"),
    CASHBACK("add_new_cashback_campaigns"),
    RESET_PASSWORD("reset_passcode"),
    COMPLETION("change_status_for_pending_transaction"),
    MANUAL_REGISTRATION("view_and_approve_customer_kyc_requests_tickets"),
    QCB_TECH_TICKET("qcb_rejection_registration_view_and_approve"),
    P2P_INWARD_REVERSAL("change_ticket_status"),
    //PERIODIC_REJECTED_TRANSFER("")
    ;
	

	private final String value;

	TicketCategoryMapping(String value) {
		this.value = value;
	}

	public String getValue() {
		return value;
	}
}
