package com.finnomo.mw.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IdDetail {

	private static final long serialVersionUID = -3211851642260698578L;

	public enum ResidentIdType {
		QID, PASSPORT, QatarID, PP, CRID, GCCID
	}

	private ResidentIdType idType;

	private String idNumber;

	private Long idExpiry;

	private String visaNumber;

	private Long visaExpiry;

}
