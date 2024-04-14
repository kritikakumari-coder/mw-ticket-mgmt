package com.finnomo.mw.dto;

import java.util.List;

import javax.validation.constraints.Pattern;

import com.finnomo.mw.core.model.SignatoryModel.SignatoryUserType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author sagar.kalra
 */

@NoArgsConstructor
@AllArgsConstructor
@Data
public class SignatoryUpdateModel {

	private Long authSignId;
	@Pattern(regexp = "^[^0-9]+$", message = "value can contain only alphabets and special chars+space")
	private String name;

	private String lastName;

	private String otherName;

	private IdDetail idDetails;

	private String nationality;

	private Long dob;

	private String countryOfBirth;

	private String countryOfStudy;

	private String countryOfResidence;

	private String residence;

	@Pattern(regexp = "[YN]", message = "value either Y or N")
	private String attachment;

	private CustomerAddressDTO currentAddress;

	private CustomerAddressDTO permanentAddress;

	private Boolean isRfiRequired;

	private String rfiFields;

	private String signatoryId;

	private String profession;

	private List<String> signatoryImageIds;

	private SignatoryUserType userType;

}
