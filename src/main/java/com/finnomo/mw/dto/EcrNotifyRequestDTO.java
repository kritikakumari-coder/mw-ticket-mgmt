package com.finnomo.mw.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EcrNotifyRequestDTO {
    private String mobile;

    private String idType;

    private String idNumber;

    private String externalSystemRefId;

    private Long customerId;
}