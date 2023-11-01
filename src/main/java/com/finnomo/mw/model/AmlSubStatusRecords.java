package com.finnomo.mw.model;

import java.sql.Timestamp;

import com.finnomo.mw.core.model.CustomerProfile.ThirdPartyStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class AmlSubStatusRecords {

	public enum Mode {
		PERIODIC, NORMAL, RETRY, CALLBACK, RFI_RESUBMIT, TICKET
	}

	private Long id;
	private Long mwRegulatoryRequest;
	private Mode modes;
	private ThirdPartyStatus amlStatus;
	private String amlCode;
	private String rfiFlag;
	private String rfiTags;
	private String amlMessage;
	private Timestamp creationTimestamp;
	private Timestamp updateTimestamp;
}
