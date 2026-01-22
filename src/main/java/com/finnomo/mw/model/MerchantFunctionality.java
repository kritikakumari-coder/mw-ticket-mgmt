package com.finnomo.mw.model;

import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class MerchantFunctionality {

   
    private Long id;

    private Long orgId;

    private String functionality;

    private String updatedBy;

    private String channel;

    private Timestamp createdAt;
   
    private Timestamp updatedAt;

}