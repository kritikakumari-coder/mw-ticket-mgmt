package com.finnomo.mw.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder
public class AuthReversalTicketDTO {
    private String approveReason;
    private String approveStatus;
    private String comment;
    private Long ticketId;
}
