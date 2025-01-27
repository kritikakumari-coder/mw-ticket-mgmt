package com.finnomo.mw.dto;

import com.finnomo.mw.enums.Channel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class BulkReKycCustomRequestDto {

    private Long customerId;
    private Channel channel;
    private String correlationId;
    private Long requestId;
    private String deviceId;
    private String deviceType;
    private String langugage;
}
