package com.finnomo.mw.service.impl;

import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.TicketRatingRequestDto;
import com.finnomo.mw.entity.TicketRating;
import com.finnomo.mw.mw.repo.MWTicketRatingRepository;
import com.finnomo.mw.service.TicketRatingService;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class TicketRatingServiceImpl implements TicketRatingService {

    private final MWTicketRatingRepository mwTicketRatingRepository;

    private final ResponseDTOBuilder responseDTOBuilder;

    @Override
    public ResponseDTO saveTicketRating(HttpServletRequest request, TicketRatingRequestDto ticketRatingRequestDto) {
        log.info("Inside TicketRatingServiceImpl saveTicketRating:{}", ticketRatingRequestDto);
        Long customerId = Utility.getCustomerId(request);
        ValidatorUtility.isNotNull(customerId, ResponseCodeConstants.INVALID_REQUEST_CODE);
        Optional<TicketRating> ticketRatingList = mwTicketRatingRepository.findByCustomerIdAndTicketId(String.valueOf(customerId), ticketRatingRequestDto.getTicketId());
        if (ticketRatingList.isPresent()) {
            return responseDTOBuilder.build(ResponseCodeConstants.INVALID_REQUEST_CODE, "Rating already exists");
        } else {
            TicketRating ticketRating = new TicketRating();
        ticketRating.setTicketId(ticketRatingRequestDto.getTicketId());
        ticketRating.setCustomerId(String.valueOf(customerId));
        ticketRating.setRating(ticketRatingRequestDto.getRating());
        ticketRating.setComment(ticketRatingRequestDto.getComment());
        mwTicketRatingRepository.save(ticketRating);
        return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE, ticketRating);
            
        }
    }

    @Override
    public ResponseDTO getTicketRating(HttpServletRequest request, String ticketId) {
        log.info("Inside TicketRatingServiceImpl getTicketRating for ticketId: {}", ticketId);
    
    Long customerId = Utility.getCustomerId(request);
    ValidatorUtility.isNotNull(customerId, ResponseCodeConstants.INVALID_REQUEST_CODE);

    Optional<TicketRating> ticketRating = mwTicketRatingRepository.findByCustomerIdAndTicketId(
            String.valueOf(customerId), ticketId);

    if (ticketRating.isPresent()) {
        return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE, ticketRating.get());
    } else {
        return responseDTOBuilder.build(ResponseCodeConstants.NO_DATA_FOUND_CODE, "No record found");
    }
        
    }
}
