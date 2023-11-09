package com.finnomo.mw.dto;

import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class CustomerImageIdMappingDTO {

	private Long id;
	private Long customerId;
	private Long imageId;
	private Timestamp createdTimestamp; 
	private Timestamp updatedTimestamp; 
	private String systemReferenceId; //for ECR
}