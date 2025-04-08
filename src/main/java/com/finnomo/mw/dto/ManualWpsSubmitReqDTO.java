/**
 * 
 */
package com.finnomo.mw.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author shiv1.pandey
 *
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ManualWpsSubmitReqDTO {

	private Long orgId;
	private String ccNo;
}
