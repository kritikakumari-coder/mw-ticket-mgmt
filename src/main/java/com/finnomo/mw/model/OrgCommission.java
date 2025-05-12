package com.finnomo.mw.model;

import java.io.Serializable;
import java.sql.Timestamp;

import com.finnomo.mw.enums.ChargedOnType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrgCommission implements Serializable {

	private static final long serialVersionUID = 7943145575175246036L;

	public enum CommssionType {
		PERCENTAGE, FLAT
	}

	public enum TxnType {
		DEFAULT, DYNAMIC
	}

	private Long id;
	private String txnType;
	private Double slabStart;
	private Double slabEnd;
	private CommssionType commissionType;
	private Double commissionValue;
	private Double commissionValueFlat;
	private String orgCode;
	private String commissionSource;
	private Timestamp dateTimeCreated;
	Timestamp dateTimeOfLastUpdate;
	private Double merchantCommissionValue;
	private Double merchantCommissionValueFlat;
	private String txnSubType;
	private ChargedOnType chargedOn;
}
