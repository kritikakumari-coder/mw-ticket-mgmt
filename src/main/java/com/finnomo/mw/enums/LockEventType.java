package com.finnomo.mw.enums;

/**
 * @author sagar.kalra
 */
public enum LockEventType {

	/* LOCK */
	TEMP_LOCK, PERM_LOCK, QID_EXP_LE_30D, QID_EXP_GR_30D, DORMIAT, PSPRT_EXP_LE_30D, PASSPORT_REGISTRATION, FRD_LOCK,
	PERM_BLACKLIST, TXN_LOCK, FRD_TXN_LOCK, DELINKED, QID_UPGRADE, PASSPORT_EXPIRED, AML_REJECTED, AML_PENDING,
	KYC_REJECTED, QCB_REJECTED, AML_PERIODIC_REJECTED, CR_EXP_LE_30D, CR_EXP_GR_30D, DEREGISTER, GCCID_EXP_GR_30D,
	GCCID_EXP_LE_30D,

	/* UNLOCK */
	TEMP_UNLOCK, PERM_UNLOCK, QID_EXTENDED, QID_EXTENDED_LE_30, GCCID_EXTENDED, GCCID_EXTENDED_LE_30, PASSPORT_EXTENDED,
	FRD_UNLOCK, TXN_UNLOCK, FRD_TXN_UNLOCK, PERM_BLACKLIST_UNLOCK, KYC_APPROVED, DELINKED_UNLOCK, AML_APPROVED,
	AML_PERIODIC_APPROVED, CR_EXTENDED, CR_EXTENDED_LE_30;

	public static LockEventType getLockEventFromUnockEvent(LockEventType unlockType) {

		LockEventType lockType = null;
		if (unlockType != null) {
			switch (unlockType) {
			case TEMP_UNLOCK:
				lockType = LockEventType.TEMP_LOCK;
				break;
			case PERM_UNLOCK:
				lockType = LockEventType.PERM_LOCK;
				break;
			case FRD_UNLOCK:
				lockType = LockEventType.FRD_LOCK;
				break;
			case TXN_UNLOCK:
				lockType = LockEventType.TXN_LOCK;
				break;
			case FRD_TXN_UNLOCK:
				lockType = LockEventType.FRD_TXN_LOCK;
				break;
			case PASSPORT_EXTENDED:
				lockType = LockEventType.PASSPORT_EXPIRED;
				break;
			case QID_EXTENDED:
				lockType = LockEventType.QID_EXP_GR_30D;
				break;
			case CR_EXTENDED:
				lockType = LockEventType.CR_EXP_GR_30D;
				break;
			case PERM_BLACKLIST_UNLOCK:
				lockType = LockEventType.PERM_BLACKLIST;
				break;
			case KYC_APPROVED:
				lockType = LockEventType.KYC_REJECTED;
				break;
			case QID_EXTENDED_LE_30:
				lockType = LockEventType.QID_EXP_LE_30D;
				break;
			case CR_EXTENDED_LE_30:
				lockType = LockEventType.CR_EXP_LE_30D;
				break;
			case DELINKED_UNLOCK:
				lockType = LockEventType.DELINKED;
				break;
			case AML_APPROVED:
				lockType = LockEventType.AML_PENDING;
				break;
			case AML_PERIODIC_APPROVED:
				lockType = LockEventType.AML_PERIODIC_REJECTED;
				break;
			case DEREGISTER:
				lockType = LockEventType.DEREGISTER;
				break;
			case DORMIAT:
				lockType = LockEventType.DORMIAT;
				break;
			default:
		}
	}
		return lockType;
	}
}
