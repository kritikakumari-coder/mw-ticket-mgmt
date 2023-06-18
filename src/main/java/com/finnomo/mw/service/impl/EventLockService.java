package com.finnomo.mw.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.enums.LockEventType;
import com.finnomo.mw.model.LockingGrid;
import com.finnomo.mw.model.LockingGrid.AMLLock;
import com.finnomo.mw.model.LockingGrid.KYCLock;
import com.finnomo.mw.model.LockingGrid.ProfileLock;
import com.finnomo.mw.model.LockingGrid.TransactionLock;
import com.finnomo.mw.mw.repo.LockingGridRepository;

import lombok.extern.slf4j.Slf4j;

/**
 * @author sagar.kalra
 */

@Service
@Slf4j
public class EventLockService {

	@Autowired
	private LockingGridRepository lockGridRepository;

	public void lockByEvent(Long customerId, String mobile, LockEventType lockType) {
		try {
			log.info("lockByEvent started for customerId: {}", customerId);

			LockingGrid lockGrid = LockingGrid.builder().amlLock(AMLLock.getAmlLock(lockType)).customerId(customerId)
					.kycLock(KYCLock.getKycLock(lockType)).lockEventType(lockType).mobileNumber(mobile)
					.profileLock(ProfileLock.getProfileLock(lockType)).txnLock(TransactionLock.getTxnLock(lockType))
					.build();
			log.info("insertGridLock updated lockGrid:{}", lockGrid);

			lockGridRepository.saveAndFlush(lockGrid);
			log.info("lockByEvent completed for customer: {}", customerId);

		} catch (Exception e) {
			log.error("customerId :: {},  insertGridLock Error:{}", customerId, e.getMessage());
		}
	}

}
