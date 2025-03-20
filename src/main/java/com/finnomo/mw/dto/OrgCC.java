package com.finnomo.mw.dto;

import java.sql.Timestamp;

import com.finnomo.mw.enums.OrgWpsStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrgCC {

	
	private Long id;
	
	private String ccNo;
	
	private String ccName;
	
	private String ccExpiry;
	
	private Long orgId;
	
	private String ccFrontImageId;
	
	private String ccBackImageId;
	
	private Boolean isPrimary;
	
	private OrgWpsStatus wpsStatus;
	
	private String m2pEntityId;
	
	private Boolean isDelinked;

	private String wpsRemark;
	
	private Timestamp createdTimestamp;
	
	private Timestamp updatedTimestamp;
	
	private String primaryCCNo;
	
	private Timestamp m2pRegDateTime;

}
