package com.finnomo.mw.dto;

import com.finnomo.mw.enums.VendorCodeEnum;
import lombok.Builder;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
@Builder
public class IMTCancelTransDTO {

	@NotNull
	private String vendorCode;

	@NotNull
	private String txnId;

	@NotNull
	private String otherSystemTxnId;

	@NotNull
	private String reason;
}
