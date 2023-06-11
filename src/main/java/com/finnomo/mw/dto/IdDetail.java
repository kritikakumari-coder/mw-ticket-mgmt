package com.finnomo.mw.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IdDetail {

	public enum ResidentIdType {
		QID, PASSPORT, QatarID, PP, CRID, GCCID, VISA
	}

	private ResidentIdType idType;

	private String idNumber;

	private Long idExpiry;

	private String visaNumber;

	private Long visaExpiry;

}
