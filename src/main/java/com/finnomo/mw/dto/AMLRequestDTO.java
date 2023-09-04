package com.finnomo.mw.dto;

import java.io.Serializable;

import com.finnomo.mw.enums.ActionType;
import com.finnomo.mw.enums.Channel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * @author sagar.kalra
 */

@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AMLRequestDTO implements Serializable {

	private static final long serialVersionUID = 8142723447069439338L;

	private Long requestId;

	private Long customerId;

	private Channel channel;

	private ActionType thirdPartyAction;

	private String status;
	
	private boolean amlStatusUpdateCheck;
}