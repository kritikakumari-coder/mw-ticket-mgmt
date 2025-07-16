package com.finnomo.mw.dto;

import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VibanAllocation {

   private Long id;

	private Long customerId;

	private String viban;

	private Boolean isAutoAllocation;

	private Boolean feeWaived;

	private String ticketId;

	private String txnId;

	private String status;

	private Double fee;

	private Timestamp requestedTimestamp;

	private Timestamp allocatedTimestamp;

}
