package com.finnomo.mw.service.impl;

import java.util.List;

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

	public void unlockByEvent(Long customerId, String mobile, LockEventType unlockType) {
		
		try {
		log.info("CustomerId:{}, Mobile:{}, unlockGrid started:{}", customerId, mobile, unlockType);

		List<LockingGrid> lockGrid = findAllByCustomerIdAndLockEventType(customerId, LockEventType.getLockEventFromUnockEvent(unlockType));
		log.info("CustomerId:{}, unlockGrid, lockGrid:{}", customerId, lockGrid);

		if (!(lockGrid.isEmpty() || lockGrid == null)) {
			archiveLockingEvent(customerId, lockGrid);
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
	
	public void archiveLockingEvent(Long customerId, List<LockingGrid> lockGrid) {

		try {
			log.info("CustomerId:{}, archiveLockingGrid Started", customerId);
			
			for(LockingGrid grid : lockGrid) {
				grid.setDeleted(true);
			}
			
			lockGridRepository.saveAll(lockGrid);
			log.info("CustomerId:{}, archiveLockingGrid Completed for LockGrid : {}", customerId, lockGrid);
		} catch (Exception e) {
			log.info("CustomerId:{}, archiveLockingGrid Error:{}", customerId, e);
		}

	}

}
