package com.finnomo.mw.dto;

import java.io.Serializable;
import java.util.List;

import com.finnomo.mw.core.model.AgentDetail.AgentLevel;
import com.finnomo.mw.core.model.CustomerProfile.UserSubType;
import com.finnomo.mw.core.model.CustomerProfile.UserType;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@Builder
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class FetchDto implements Serializable {

	private static final long serialVersionUID = 3903240515889955739L;

	@Schema(description = "This is organization code field")
	private String organizationId;
	@Schema(description = "This is ticket number field")
	private String ticketNumber;
	@Schema(description = "This is nationality field")
	private String nationality;
	@Schema(description = "This is user sub type field")
	private UserSubType userSubType;
	@Schema(description = "This is user type field")
	private UserType userType;
	@Schema(description = "This is mobile field")
	private String mobile;
	@Schema(description = "This is agent type field")
	private String agentType;
	@Schema(description = "This is email id field")
	private String emailId;
	@Schema(description = "This is journey code field before signup")
	private String journeyCode;
	@Schema(description = "This is store mobile number field")
	private String storeMobileNo;
	@Schema(description = "This is store unique id field")
	private String storeUniqueId;
	@Schema(description = "This is searchText field for contains search")
	private String searchText;
	@Schema(description = "This is the terminalId field")
	private Long terminalId;
	@Schema(description = "This is the terminalListDto field")
	private List<String> storeId;

	@Schema(description = "This is agent id field for agent access rights")
	private String agentId;
	
	private AgentLevel agentLevel;
}
