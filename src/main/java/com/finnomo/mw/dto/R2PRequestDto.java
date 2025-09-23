package com.finnomo.mw.dto;

import lombok.*;

@Setter
@Getter
@ToString
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class R2PRequestDto {

    private String txnId;
    private String transactionType;
    private String transactionStatus;
    private Status status;

    public enum Status {
        REJECTED, EXPIRED, PAID, PARTIAL_PAID, PENDING
    }
}
