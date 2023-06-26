package com.finnomo.mw.dto;

import java.util.List;

import javax.validation.constraints.NotNull;

import io.swagger.v3.oas.annotations.media.Schema;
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
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ViewTicketCategoryDto {

	private String language;

	@Schema(description = "This is categoryType field")
	@NotNull
	private String categoryType;

	@Schema(description = "This is access right names field")
	private List<String> accessRightNames;

}
