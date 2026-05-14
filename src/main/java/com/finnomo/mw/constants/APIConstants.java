package com.finnomo.mw.constants;

public class APIConstants {

	private APIConstants() {
	}

	public static final String API_VERSIONING = "/v1";
	public static final String SERVICE = "/ticketingService";
	public static final String TICKET = "/ticket";
	public static final String SEARCH_TICKET = "/searchTicket";
	public static final String VIEW = "/view/{ticketId}";
	public static final String AML_RFI_TICKET = "/amlRfiForTicket";


	public static final String UPDATE = "/update";
	public static final String BULK = "/bulk";
	public static final String DETAILS = "/details";
	
	public static final String CATEGORIES = "/categories";
	public static final String GENERATION = "/generation";
	public static final String GET = "/get";
	public static final String DOWNLOAD = "/download";	
	public static final String QCB = "/qcb";
	public static final String APPROVE = "/approve";
	public static final String REJECT = "/reject";
	
	public static final String CREATE = "/create";
	public static final String REFUND = "/refund";
	public static final String COMPLETION = "/completion";
	
	public static final String ATM_DISPUTE = "/atm-dispute";
	public static final String M2M = "/m2m";
	public static final String FETCH = "/fetch";
	public static final String STORE = "/store";
	public static final String ORGANIZATION = "/organization";
	public static final String API_WEB_VERSIONING = "/bo";
	public static final String MANUAL_WPS_SUBMIT = "/manualWpsSubmit";
	public static final String HOLD_AMOUNT_RELEASE_COMPLETE = "/m2p/release/complete";
	public static final String MANUAL_ADJUSTMENT = "/manualAdjustment";
	public static final String COMPLETE = "/complete";
	public static final String TXN_COMPLETION_ADD_MONEY = "/completeVibanAddMoneyRefund";
	
	public static final String REVERSAL = "/reversal";
	public static final String PENDING = "/pending";
	public static final String TXN_COMPLETION = "/txnCompletion";
	public static final String REVERT = "/revert";
    public static final String CHECK_VALIDATE_OFFUS_FILE_TICKET_ACTION = "/offUsFileTicketAction";
    //rekyc
    public static final String PROCESS_REKYC = "/processReKyc";
	public static final String REVERSAL_TICKET = "/reversal-ticket";
	//wps pdd
	public static final String UPDATE_M2P_ENTITIES = "/checkAndUpdateM2PEntities";
	public static final String OCR_JOURNEY_FOR_KYC = "/v1/createOcrJourneyForKyc";//cr438
	public static final String ATN_RESOLUTION = "/atnResolution";
	public static final String PARTNER_SETTLEMENT_RATE = "/partnerSettlementRate";
    public static final String ALLOCATE_IBAN = "/v1/iban/allocate";
    public static final String COMPLETE_IBAN_REQUEST_TXN = "/iban/completeTxn";
    public static final String UPDATE_IBAN_ALLOCATION_STATUS = "/v1/iban/updateAllocationStatus";

	//for r2p account-mgmt
	public static final String  UPDATE_TRANSACTION_STATUS_IN_R2P = "/r2p-update-transaction-status";

    public static final String TICKET_RATING = "/rating";
    public static final String RESOLVE_TICKET = "/resolve";
    public static final String MERCHANT_FUNCTIONALITY = "/v1/merchant-functionality";
    public static final String SLASH = "/";

	//pdd76
	public static final String NOTIFY_CUSTOMER = "/v1/ext/notify";

}
