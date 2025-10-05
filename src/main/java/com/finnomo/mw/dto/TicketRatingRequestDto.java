package com.finnomo.mw.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TicketRatingRequestDto {

    private String ticketID;

    private String customerID;

    private String rating;

    private String comment;

   
}
