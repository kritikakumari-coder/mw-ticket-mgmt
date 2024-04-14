package com.finnomo.mw.core.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * @author sagar.kalra
 */

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerWallet extends Wallet {

	public enum WalletType {
		CUSTOMER, STORE, ORGANIZATION, MERCHANT, SYSTEM, UNSETTLED
	}

	public enum WalletStatus {
		ACTIVE, DISABLED
	}

	private Long id;

	private Long customerWalletId;

	private Long customerId;

	private Boolean isEnabled;

	private Boolean deleted;

	private WalletType walletType;

	private WalletStatus walletStatus;

	private Integer lockVersion;

}
