package com.finnomo.mw.model;

import java.sql.Timestamp;
import java.util.List;

import com.finnomo.mw.core.model.CustomerProfile.ThirdPartyStatus;
import com.finnomo.mw.enums.ActionType;
import com.finnomo.mw.enums.RegulatoryRequestType;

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
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class MWRegulatoryRequest {


	private Long id;
	private String moduleName;
	private Long customerId;
	private ActionType action;
	private ThirdPartyStatus status;
	private String message;
	private String messageId;
	private Long requestId;
	private Integer retryCounter;
	private Boolean isRfiResubmit;
	private Boolean rfiFlag;
	private String dtoType;
	private String dtoData;
	private String rejectionReason;
	private String transactionId;
	private String referenceId;
	private RegulatoryRequestType regulatoryRequestType;
	private List<MWRegulatoryRequestStep> mWRegulatoryRequestStep;
	private List<AmlSubStatusRecords> amlSubStatusRecords;
	private Timestamp creationTimestamp;
	private Timestamp updateTimestamp;

}
