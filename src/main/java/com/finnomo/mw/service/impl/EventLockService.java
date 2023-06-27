package com.finnomo.mw.service.impl;

import java.util.List;

import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.enums.LockEventType;
import com.finnomo.mw.model.LockGridHistory;
import com.finnomo.mw.model.LockingGrid;
import com.finnomo.mw.model.LockingGrid.AMLLock;
import com.finnomo.mw.model.LockingGrid.KYCLock;
import com.finnomo.mw.model.LockingGrid.ProfileLock;
import com.finnomo.mw.model.LockingGrid.TransactionLock;
import com.finnomo.mw.mw.repo.LockingGridHistoryRepository;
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
	
	@Autowired
	private LockingGridHistoryRepository lockingGridHistoryRepository;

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

	public void unlockByEvent(Long customerId, String mobile, LockEventType unlockType) {
		
		try {
		log.info("CustomerId:{}, Mobile:{}, unlockGrid started:{}", customerId, mobile, unlockType);

		List<LockingGrid> lockGrid = findAllByCustomerIdAndLockEventType(customerId, LockEventType.getLockEventFromUnockEvent(unlockType));
		log.info("CustomerId:{}, unlockGrid, lockGrid:{}", customerId, lockGrid);

		if (!CollectionUtils.isEmpty(lockGrid)) {
			lockGrid.forEach(this::archiveLockingEvent);
			lockGridRepository.deleteAll(lockGrid);
		}

		log.info("CustomerId:{}, unlockGrid completed", customerId);
		} catch (Exception e) {
			log.error("CustomerId:{}, unlockGrid Error:{}", customerId, e);
		}
	}
	public List<LockingGrid> findAllByCustomerIdAndLockEventType(Long customerId,
			LockEventType lockEventFromUnockEvent) {
		return lockGridRepository.findAllByCustomerIdAndLockEventType(customerId, lockEventFromUnockEvent);
	}

	private void archiveLockingEvent(LockingGrid lockGrid) {
		LockGridHistory gridHistory = LockGridHistory.builder().amlLock(lockGrid.getAmlLock())
				.customerId(lockGrid.getCustomerId()).kycLock(lockGrid.getKycLock())
				.lockEventType(lockGrid.getLockEventType()).mobileNumber(lockGrid.getMobileNumber())
				.profileLock(lockGrid.getProfileLock()).txnLock(lockGrid.getTxnLock())
				.creationTimestamp(lockGrid.getCreationTimestamp()).build();
		lockingGridHistoryRepository.saveAndFlush(gridHistory);
	}

}
