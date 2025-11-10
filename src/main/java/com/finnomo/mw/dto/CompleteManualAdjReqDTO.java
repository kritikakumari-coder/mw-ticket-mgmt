package com.finnomo.mw.dto;

import com.finnomo.mw.enums.TicketStatus;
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
public class CompleteManualAdjReqDTO {
    private String ticketId;
    private String ticketStatus;
    private String comment;
}
