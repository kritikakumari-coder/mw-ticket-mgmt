package com.finnomo.mw.dto;

import java.sql.Timestamp;

import com.finnomo.mw.core.model.CustomerProfile.UserType;
import com.finnomo.mw.enums.Channel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class DormancyHistory {

    private Long customerId;

    private UserType userType;

    private Channel channel;

    private String agentId;

    private String agentName;

    private String ticketId;

    private Timestamp dormancyDate;

    private Timestamp reactivationDate;

    private Timestamp creationTimestamp;

}