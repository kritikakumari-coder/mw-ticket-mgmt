package com.finnomo.mw.dto;

import java.io.Serializable;

import com.finnomo.mw.enums.ChargedOnType;
import com.finnomo.mw.model.OrgCommission.CommssionType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrganisationServiceChargeDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Double startRange;
	private Double endRange;
	private Double vodafoneComm;
	private Double vodafoneCommFlat;

	private CommssionType commisionType;
	private Double merchantCommissionValue;
	private Double merchantCommissionValueFlat;
	private String txnSubType;
	private String commissionSource;
	private String txnType;
	private ChargedOnType chargedOn;

}
