package com.finnomo.mw.dto;

import java.util.ArrayList;
import java.util.List;

import com.finnomo.mw.core.model.Address;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.CustomerKyc;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.OrgSubKYC;
import com.finnomo.mw.core.model.OrganizationDetails;
import com.finnomo.mw.core.model.SignatoryModel;
import com.finnomo.mw.core.model.UserDetail;
import com.finnomo.mw.model.OrgCommission;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class MerchantCoreMasterData {

	private CustomerProfile customerProfile;
	private CustomerKyc customerKyc;
	private List<OrgSubKYC> orgSubKycList;
	private List<Address> orgAddress;
	private OrganizationDetails organizationDetails;
	private UserDetail userDetail;
	private List<SignatoryModel> signatories;
	private SignatoryModel powerOfAttorney;
	private List<OrgCommission> orgServiceCharge;
	private AgentDetail agentDetail;


	public void addOrgAddress(Address address) {
		if (this.orgAddress == null)
			orgAddress = new ArrayList<>();
		this.orgAddress.add(address);
	}

	public void addSignatory(SignatoryModel signatoryModel) {
		if (this.signatories == null)
			signatories = new ArrayList<>();
		this.signatories.add(signatoryModel);
	}
}