package com.finnomo.mw.dto;

import javax.validation.constraints.NotNull;

import com.finnomo.mw.core.enums.TransactionAction;
import com.finnomo.mw.enums.TransactionType;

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
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class UserValidationDto {

	@NotNull
	private String identifier;
	@NotNull
	private Double actualAmount;
	@NotNull
	private Double totalAmount;
	@NotNull
	private TransactionAction txnAction;
	@NotNull
	private TransactionType txnType;
	private String vendorCode;

}
