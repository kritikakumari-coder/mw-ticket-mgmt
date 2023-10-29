package com.finnomo.mw.model;

import java.sql.Timestamp;

import com.finnomo.mw.core.model.CustomerProfile.ThirdPartyStatus;
import com.netflix.discovery.shared.transport.decorator.EurekaHttpClientDecorator.RequestType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class MWRegulatoryRequestStep {

	
	private Long id;
	private Long mwRegulatoryRequest;
	private Long requestDetailsId;
	private RequestType requestType;
	private ThirdPartyStatus status;
	private String message;
	private Timestamp creationTimestamp;
	private Timestamp updateTimestamp;
}
