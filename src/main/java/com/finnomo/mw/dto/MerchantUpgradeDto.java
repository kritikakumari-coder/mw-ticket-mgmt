package com.finnomo.mw.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.finnomo.mw.core.model.Address;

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
@JsonIgnoreProperties(ignoreUnknown = true)
public class MerchantUpgradeDto {
	
	private Long customerId;

	private Address addressOfHQ;

}
