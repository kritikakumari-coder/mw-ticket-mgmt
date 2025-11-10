package com.finnomo.mw.service;

import javax.servlet.http.HttpServletRequest;

import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.TicketRatingRequestDto;

public interface TicketRatingService {
    
    ResponseDTO saveTicketRating(HttpServletRequest request, TicketRatingRequestDto ticketRatingRequestDto);

    ResponseDTO getTicketRating(HttpServletRequest request, String ticketId);

    
}
