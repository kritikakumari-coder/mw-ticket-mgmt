package com.finnomo.mw.core.enums;

/**
 * @author sagar.kalra
 */

public enum BusinessWalletType {
	
	
	/*
	 * Business wallet which are created internally by system.
	 * No Profile of such wallet will exist
	 */
	INTERNAL_COMISSION(230920209990000L),
	EXTERNAL_COMISSION(230920209990001L),
	EXTERNAL(230920209990002L),
	RECHARGE(230920209990003L),
	PEER_TO_BANK(230920209990004L),
	PEER_TO_PEER(230920209990005L), 
	DISPUTE(230920209990006L),
	REVERSAL(230920209990007L),
	FRAUD(230920209990008L),
	RECEIVE_MONEY(230920209990009L),
	REMITTANCE(230920209990010L),
	SYSTEM(230920209990011L),
	CUSTOMER_CASHIN(230920209990012L),
	CUSTOMER_CASHOUT(230920209990013L),
	STORE_CASHOUT(230920209990014L),
	STORE_CASHIN(230920209990015L),
	INTERNAL_COMISSION_PRE_FUNDED(230920209990031L),
	/*
	 * Business wallet which are created as organisation with wallet type business.
	 * Organisation profile of such wallet will exist.
	 */
	ADD_MONEY_PRE_FUNDED(23990016L),
	POOL_WALLET(230920209990017L),
	ADD_MONEY_BANK(230920209990018L),
	BANK_CASHOUT(230920209990019L),
	REVERSAL_CHARGES(230920209990020L),
	/*
	 * QCB VodafoneExternalWallet.
	 */
	VODAFONE_EXTERNAL_WALLET(230920209990021L),
	/*
	 * QCB VodafoneCommissionWallet.
	 */
	VODAFONE_COMMISSION_WALLET(230920209990023L),
	/*
	 * Unsettled Wallet for De registered customers money reversal.
	 */
	UNSETTLED_WALLET(230920209990022L),
	/*
	 * Government Bank Wallet for periodic aml rejected customers money reversal.
	 */
	GOVERNMENT_BANK(230920209990024L),
	/*
	 * Wallet for ATM Cash In & Cash Out.
	 */
	ATM_CASHIN_WALLET(230920209990025L),
	ATM_CASHOUT_WALLET(230920209990026L),
	
	/**
	 * P2P OffUs internal wallet 
	 */
	P2P_OFFUS_WALLET(230920209990027L),
	
	/**
	 * P2P OffUs external wallet 
	 */
	P2P_OFFUS_EXTERNAL_WALLET(230920209990028L),
	
	P2P_UNREGISTERED_WALLET(230920209990029L),
	/**
	 * Parked Wallet
	 */
	PARKED_WALLET(230920209990030L),
    /**
	 * Referral and cash-back wallet
	 */
	CASHBACK_WALLET(230920209994422L), CASHBACK_BANK_WALLET(230920209999925L),
	MC_WALLET(230920209990041L);

	private Long businessWalletId;
	
	public Long getBusinessWalletId() {
		return this.businessWalletId;
	}
	private BusinessWalletType(Long businessWalletId) {
		this.businessWalletId = businessWalletId;
	}
	public static BusinessWalletType fetchBusinessWalletTypebyId(Long businessWalletId) {
		BusinessWalletType[] businessWalletTypes = BusinessWalletType.values();
		for(BusinessWalletType busWalletType : businessWalletTypes) {
			if(busWalletType.getBusinessWalletId().equals(businessWalletId)) {
				return busWalletType;
			}
		}
		return null;
	}
}
