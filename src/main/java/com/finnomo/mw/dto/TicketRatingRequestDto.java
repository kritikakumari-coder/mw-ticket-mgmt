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

    private String ticketId;

    private Integer rating;

    private String comment;

   
}
