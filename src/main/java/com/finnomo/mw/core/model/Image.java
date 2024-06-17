package com.finnomo.mw.core.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * @author sagar.kalra
 */
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Image {

	public enum ImageType {

		AGREEMENT_FRONT, AGREEMENT_BACK, COMMERCIAL_REGISTRATION_FRONT, COMMERCIAL_REGISTRATION_BACK,
		COMPUTER_CARD_FRONT, COMPUTER_CARD_BACK1, COMPUTER_CARD_BACK2, COMPUTER_CARD_BACK3, SIGNATORY_QID_FRONT,
		SIGNATORY_QID_BACK, SIGNATORY_PASSPORT_FRONT, SIGNATORY_PASSPORT_BACK, TRADE_LICENSE_FRONT, TRADE_LICENSE_BACK,
		IBAN_FRONT, IBAN_BACK, POWER_OF_ATTORNEY_FRONT, POWER_OF_ATTORNEY_BACK, AGENT_QID_FRONT, AGENT_QID_BACK,
		AGENT_PASSPORT_FRONT, AGENT_PASSPORT_BACK, ORGANIZATION_PROFILE_IMAGE, AGENT_PROFILE_IMAGE,
		MERCHANT_REGISTRATION_FORM, SELF_IMG, RID_FRONT_IMG, RID_BACK_IMG, PROFILE_IMG, CONSENT_FRM, AML_RID_FRONT,
		AML_RID_BACK, VISA_IMG,WPS_AGREEMENT_FORM, ID_IMG,MERCHANT_LOGO,
	    SHAREHOLDER_QID_BACK,SHAREHOLDER_QID_FRONT,SHAREHOLDER_PASSPORT_BACK,SHAREHOLDER_PASSPORT_FRONT,SHAREHOLDER_GCCID_FRONT
	    ,SHAREHOLDER_GCCID_BACK;
	}

	private Long imageId;
	private ImageType imageType;
	private String fileType;
	private Boolean isEnabled;
	private String signatoryId;
	private String resourcePath;
	private String userDetailId;
	private Long customerId;
    private String externalSystemRefId;
}
