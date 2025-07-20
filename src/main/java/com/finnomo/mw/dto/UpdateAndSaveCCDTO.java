package com.finnomo.mw.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateAndSaveCCDTO {

	List<OrgCC> orgCCListToUpdate;
	List<OrgCC> existingOrgCCList;

}
