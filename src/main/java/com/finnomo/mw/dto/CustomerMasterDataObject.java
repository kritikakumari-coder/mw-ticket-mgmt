package com.finnomo.mw.dto;

import com.finnomo.mw.core.model.CustomerKyc;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.CustomerWallet;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * @author sagar.kalra
 */

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerMasterDataObject {

	private CustomerProfile customerProfile;

	private CustomerWallet customerWallet;

	private CustomerKyc customerKyc;

}
