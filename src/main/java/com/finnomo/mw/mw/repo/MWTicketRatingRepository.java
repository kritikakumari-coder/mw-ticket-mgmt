package com.finnomo.mw.mw.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.finnomo.mw.entity.TicketRating;

@Repository
public interface MWTicketRatingRepository extends JpaRepository<TicketRating, Long> {

    
    Optional<TicketRating> findByCustomerIdAndTicketId(String customerId, String ticketId);
}

