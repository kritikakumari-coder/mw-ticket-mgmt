package com.finnomo.mw.constants;

public class CoreConstants {

	private CoreConstants() {
	}

	public static final String TICKET = "/ticket";

	public static final String TICKET_ID = "/view/{ticketId}";
	public static final String UPDATE = "/update";
	public static final String SAVE_TICKET = "/create";
	public static final String CATEGORY = "Category";
	public static final String GET = "/get";

	public static final String AGENT_LEVEL_DATA = "/agent-level-data/";
	public static final String CUSTOMER_KYC = "/customer/kyc/";
	public static final String CUSTOMER_PROFILE = "/customer/profile/";
	public static final String SUB_KYC = "/sub-kyc/";
	public static final String SAVE_MERCHANT = "/merchant-signup/";

	public static final String DEREGISTER_CUSTOMER = "/deregister/customer/";
	public static final String DEREGISTER_ORGANIZATION = "/deregister/organization/";
	public static final String DEREGISTER_STORE = "/deregister/store/";

	public static final String ORGANIZATION_DETAILS = "/organization-details/";
	public static final String CUSTOMER_ADDRESS = "/customer/address/";
	public static final String ORGANIZATION_BANK = "/organization-bank/";
	public static final String ROLE_ACCESS_MAPPING = "/role-access-mapping/";
	public static final String USER_DETAIL = "/user-detail/";
	public static final String MERCHANT_UPGRADE = "/organization/upgrade";

	public static final String AGENT_ACCESS = "/agent-access/";
	public static final String AGENT_ACCESS_FILTER = "filter";
	public static final String IMAGES = "/images/";
	
	public static final String CUSTOMER_IMAGE_MAPPING = "/customer-images";
	public static final String CUSTOMER_RFI_FIELD = "/customer/rfi-field/";
	public static final String CUSTOMER_RFI_FIELD_SAVE_ALL = "/customer/rfi-field/all/";
	
	public static final String AGENT_DETAIL = "/agent-detail/";
	public static final String SIGNATORY_MODEL = "/agent/";
	public static final String WPS_CONSENT = "/wps-consent/";
	public static final String VF_ORGANIZATION_M2M = "/VF-Organization/m2mTransfer";

	//ECR
	public static final String ECR_CUST_ID = "/ecr-refId/ecr-custId";
	public static final String SLASH = "/";
	public static final String NOTIFY = "/external/notify";
	public static final String CUSTOMER_WALLET = "/customer/wallet/";
	public static final String CUSTOMER_AUTH = "/customer/auth/";
    public static final String RESOLVE_TICKET = "/resolveTicket";
}
