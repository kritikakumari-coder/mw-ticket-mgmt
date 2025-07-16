package com.finnomo.mw.dto;

import com.finnomo.mw.core.model.CustomerProfile;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AllocateIbanRequestDTO {

    private CustomerProfile customerProfile;
    private Boolean isAutoAllocation;
    private Boolean isTicketApproved;
    private Object payerTxnHistory;
    private Object payerPayee;
    private Object transferDTO;
    private Object commissionDTO;
    private int statusCode;
    private Boolean feeWaived;
    private Double fee;
    private VibanAllocation vibanAllocation;
    private String txnId;
}
