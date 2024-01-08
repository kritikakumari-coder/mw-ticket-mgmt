package com.finnomo.mw.dto;

import java.util.List;

import com.finnomo.mw.enums.TransactionType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class ManualAdjustmentInitiateDTO {
	private TransactionType txnType;
	private PartyDetails creditParty;
	private PartyDetails debitParty;
	private String remarks;
	private List<String> imageIds;
}
