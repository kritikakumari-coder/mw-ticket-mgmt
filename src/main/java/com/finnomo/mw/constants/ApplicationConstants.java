package com.finnomo.mw.constants;

public class ApplicationConstants {

	private ApplicationConstants() {
	}

	public static final String MS_SERVICE_ID = "15";
	public static final String CHANNEL = "channel";
	public static final String AGENT_ID = "agentId";

	public static final String APPROVED_STATUS = "SUCCESS";
	public static final String PENDING_STATUS = "PENDING";
	public static final String REJECTED_STATUS = "REJECTED";
	public static final String CLOSED_STATUS = "CLOSED";

	public static final String NO_MC = "no_mc";
	public static final String CHECKER = "checker";
	public static final String MAKER = "maker";
	public static final String MAKER_CHECKER = "maker_checker";
	public static final String EXCEPTION_IN_GETTING_LOCALE_FROM_LOCALE_CONTEXT_HOLDER = "Exception in getting locale from LocaleContextHolder {}";

	public static final String IS_MAKER = "is_maker";
	public static final String CUSTOMER_ID = "customerId";
	public static final String IS_ACTIVE = "isActive";
	public static final String REJECTION_REASON = "rejectionReason";

	public static final String APP_LANG = "appLanguage";
	public static final String APP_NAME = "appName";
	public static final String ENGLISH = "ENGLISH";
	public static final String HINDI = "HINDI";
	public static final String ARABIC = "ARABIC";

	public static final String CUSTOMER = "CUSTOMER";
	public static final String GRPC_RESPONSE_STATUS = "Received status from grpc as : {}";

	public static final String EN = "en";
	public static final String HI = "hi";
	public static final String AR = "ar";
	public static final String CUST = "CUST";
	public static final String USER_TYPE = "userType";
	public static final String FAQ = "change_ticket_status";

	public static final String SYSTEM_APPROVED = "SYSTEM APPROVED";
	public static final String SYSTEM_REJECTED = "SYSTEM REJECTED";
	public static final String IS_DELETED = "isDeleted";
	public static final String LOG_PREFIX = "ServiceAPIName : {} , Request ID:{}, Customer ID :{} -->>";
	public static final String FALLBACK_LOG = "inside fallback for url, data : {}, {}";
	public static final String AUTO_APPROVED = "SYSTEM APPROVED";

	public static final String AES_CBC_PKCS5PADDING = "AES/CBC/PKCS5PADDING";
	public static final String REQUEST_ID = "requestId";
	public static final String CORRELATION_ID = "CorrelationID";
	public static final String CORRELATION_ID_FOR_LOGGING = "X-CorrelationID";

	public static final String GE = "GE";
	public static final String MC = "MC";
	public static final String LM = "LM";
	public static final String CB = "CB";
	public static final String RM = "RM";
	public static final String TRANSACTIONS = "TRANSACTIONS";
	public static final String WEB = "WEB";

	public static final String DEVICE_LOCATION = "deviceLocation";
	public static final String IMT_TXN_PENDING_TICKET_COMPLETION = "/ticket/pending/imt-completion";
	public static final String ALL = "all";
	
	public static final String X_CORRELATION_ID = "X-CorrelationID";
	public static final String TXN_COMPLETION = "/txn-completion";
	public static final String ADD_MONEY = "/addMoney";
	public static final String COMPLETE = "/complete";
    public static final String FORWARD_SLASH = "/";
	public static final String INWARD_TRANSACTION = "/inwardTransaction";
	public static final String COMPARE_DETAILS = "/v1/update/organization/compare/";
	public static final String CANCEL_TRANSACTON = "/cancel-transaction";

	public static final String MICROSERVICE_NAME = "mw-ticket-mgmt";
	public static final String COMMA = ",";

	public static final String SIGNATORY_SHAREHOLDER_ADDITION = "SIGNATORY_SHAREHOLDER_ADDITION";
	public static final String DOCUMENT_REJECTED = "DOCUMENT";
	public static final String SELFIE_EYEGAZE_REJECTED = "SELFIE_EYEGAZE";
	public static final long Slab_Kyc_Review = 11;
    public static final long Registration_Rejected = 13;
	public static final String DEVICE_TYPE = "deviceType";
	public static final String APP_VERSION = "appVersion";
    public static final String DEVICE_ID = "deviceId";
	public static final long Tickets_Creation_Assocaited_Actions = 19;
	public static final String MOENGAGE_USER_TIMEZONE_OFFSET = "19800000";
	public static final long Account_Status_Update = 14;
    public static final long MANUAL_TRANSACTION_REVIEW = 29;
    public static final String EVENT_APPROVED_STATUS = "APPROVED";
    public static final long Manual_Kyc_Review = 10;
	public static final String MANUAL = "Manual";
	public static final String SOURCE = "source";
	public static final long TRANSACTION_STATUS = 24;
	public static final long Deregistration_Status = 31;
	public static final long Refund_Status = 33;
}
