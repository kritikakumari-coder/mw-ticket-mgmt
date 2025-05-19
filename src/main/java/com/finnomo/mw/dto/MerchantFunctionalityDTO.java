package com.finnomo.mw.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class MerchantFunctionalityDTO {

	private Boolean cashIn;

	private Boolean cashOut;

	private Boolean organizationRegistration;

	private Boolean customerRegistration;
	
	private Boolean digitalCapabilities;
	
	private Boolean utilityPayment;
	
	private Boolean cashInPOS;
	
	private Boolean customerPaymentPOS;
	private Boolean fundTransferBoCapabilities;
	private Boolean fundTransferApiCapabilities;
	private Boolean internationalRemittance;

}
