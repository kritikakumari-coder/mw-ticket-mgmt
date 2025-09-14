package com.finnomo.mw.constants;

public class ResponseCodeConstants {

	private ResponseCodeConstants() {
	}

	public static final String SUCCESS_STATUS = "SUCCESS";
	public static final String FAILURE_STATUS = "FAILURE";

	public static final String ATM_CASHIN_CODE = "55";
	public static final String ATM_CASHOUT_CODE = "56";
	public static final int SUCCESS_CODE = 20000;
	public static final int NO_DATA_FOUND_CODE = 4001;
	public static final int EXCEPTION_CODE = 5000;
	public static final int INVALID_REQUEST_CODE = 4000;
	public static final int PENDING_TXN = 9071;
	public static final int INVALID_TICKET_CATEGORY = 6539;
	public static final int INVALID_AGENT_ID = 6420;
	public static final int INVALID_AGENT_ACCESS_RIGHTS = 6421;
	public static final int INVALID_AGENT_DETAILS = 8004;
	public static final int TICKET_NOT_FOUND = 8753;
	public static final int TICKET_ALREADY_CLOSED = 7191;
	public static final int L1_L2_MISMATCH_CODE = 8003;
	public static final int KYC_UPDATED_SUCCESSFULLY = 24567;
	public static final int KYC_REJECTED_SUCCESSFULLY = 24568;

	public static final int DEREGISTERED_SUCCESSFULLY = 26538;

	public static final int BULK_TICKET_UPDATE_FAILURE = 2467;
	public static final int NO_ACTIVE_CUSTOMER_FOUND_CODE = 903;
	public static final int REQUEST_REJECTED_SUCCESSFULLY = 27894;
	public static final int PROFILE_DOES_NOT_EXISTS = 4102;

	public static final int PROVIDE_IMAGES = 1234;
	public static final int ATTACHMENT_IMAGE_DOESNT_EXISTS = 4026;

	public static final int NO_TXN_FOUND = 9774;
	public static final int ONLY_PENDING_TXN_ALLOWED_FOR_REVERSAL = 9790;
	public static final int ONLY_SUCCESS_TXN_ALLOWED_FOR_REVERSAL = 9776;
	public static final int REVERSAL_TIME_THRESHOLD_EXCEEDED = 9779;
	public static final int REVERSAL_ALREADY_DONE = 9078;
	public static final int PAYEE_DETAILS_NOT_FOUND = 3025;
	public static final int TXN_TYPE_NOT_ALLOWED_FOR_REVERSAL = 9777;
	public static final int TXN_ALREADY_EXIST_FOR_REVERSAL = 9775;
	public static final String TXN_REVERSAL_CODE = "94";
	public static final int TXN_ALREADY_COMPLETED = 5986;
	public static final int TICKET_ALREADY_CREATED = 7129;

	public static final int NO_CUSTOMER_PROFILE_FOUND_CODE = 904;
	public static final int INTERNAL_ERROR = 4039;
	public static final int FAILURE_CODE = 4007;
	public static final int PARKED_TXN_CODE = 22982;
	public static final int REVERSAL_TXN_PENDING_PARKED = 9780;
	public static final int IBAN_ALLOCATED_SUCCESS = 20004;
    public static final int SETTLEMENT_ALREADY_DONE = 9089;
    public static final Integer USER_VALIDATION_VELOCITY_FAILURE = 20010;
	public static final Integer USER_VALIDATION_VELOCITY_FAILURE_ERRORCODE = 19000;
}
