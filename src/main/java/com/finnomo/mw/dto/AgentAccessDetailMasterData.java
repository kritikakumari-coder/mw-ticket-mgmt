package com.finnomo.mw.dto;

import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.model.AgentAccessRights;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class AgentAccessDetailMasterData {

	private AgentDetail agentDetails;
	private AgentAccessRights agentAccessRights;
}
