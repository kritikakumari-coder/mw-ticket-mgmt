package com.finnomo.mw.dto;

import java.util.List;

import com.finnomo.mw.core.model.CustomerKyc;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.OrgSubKYC;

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

}