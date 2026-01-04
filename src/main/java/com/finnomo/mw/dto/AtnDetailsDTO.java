package com.finnomo.mw.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AtnDetailsDTO {

    private String ticketId;

    private String txnFailureReason;

}
