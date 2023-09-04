package com.finnomo.mw.service.impl;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.core.model.CustomerKyc;
import com.finnomo.mw.core.model.CustomerKyc.KycStatus;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.repo.CustomerKycRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.enums.LockEventType;
import com.finnomo.mw.model.LockGridHistory;
import com.finnomo.mw.model.LockingGrid;
import com.finnomo.mw.model.LockingGrid.AMLLock;
import com.finnomo.mw.model.LockingGrid.KYCLock;
import com.finnomo.mw.model.LockingGrid.ProfileLock;
import com.finnomo.mw.model.LockingGrid.TransactionLock;
import com.finnomo.mw.mw.repo.LockingGridHistoryRepository;
import com.finnomo.mw.mw.repo.LockingGridRepository;
import com.finnomo.mw.service.AmlCallService;
import com.finnomo.mw.utility.Utility;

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
	
	@Autowired
	private AmlCallService amlCallService;
	@Autowired
	private CustomerProfileRepository customerProfileRepository;
	@Autowired
	private CustomerKycRepository customerKycRepository;

	public void lockByEvent(HttpServletRequest request, Long customerId, String mobile, LockEventType lockType, KycStatus oldKycStatus, KycStatus newKycStatus) {
		try {
			log.info("lockByEvent started for customerId: {}", customerId);
			Long requestId = Utility.getRequestId(request);
			ProfileLock oldProfileStatus = getProfileStatus(null, requestId, customerId, oldKycStatus, null);

			LockingGrid lockGrid = LockingGrid.builder().amlLock(AMLLock.getAmlLock(lockType)).customerId(customerId)
					.kycLock(KYCLock.getKycLock(lockType)).lockEventType(lockType).mobileNumber(mobile)
					.profileLock(ProfileLock.getProfileLock(lockType)).txnLock(TransactionLock.getTxnLock(lockType))
					.build();
			log.info("insertGridLock updated lockGrid:{}", lockGrid);

			lockGridRepository.saveAndFlush(lockGrid);
			log.info("lockByEvent completed for customer: {}", customerId);
			
			// CR121 changes
			ProfileLock newProfileStatus = getProfileStatus(null, requestId, customerId, newKycStatus, lockType);
			if (LockEventType.DEREGISTER.equals(lockType) || !newProfileStatus.equals(oldProfileStatus)) {
				log.info("RequestId:{}, customerId : {},AML hit with new profile status :: {} Started", requestId,
						customerId, newProfileStatus);
				amlCallService.sendStatusChangeAmlNotification(request, requestId, customerId, newProfileStatus.name());
				log.info("RequestId:{}, customerId : {},AML hit with new profile status :: {} Ended", requestId,
						customerId, newProfileStatus);
			}

		} catch (Exception e) {
			log.error("customerId :: {},  insertGridLock Error:{}", customerId, e.getMessage());
		}
	}

	public void unlockByEvent(HttpServletRequest request, Long customerId, String mobile, LockEventType unlockType, KycStatus oldKycStatus, KycStatus newKycStatus) {
		
		try {
			Long requestId = Utility.getRequestId(request);
			ProfileLock oldProfileStatus = getProfileStatus(null, requestId, customerId, oldKycStatus, null);
		log.info("CustomerId:{}, Mobile:{}, unlockGrid started:{}", customerId, mobile, unlockType);

		List<LockingGrid> lockGrid = findAllByCustomerIdAndLockEventType(customerId, LockEventType.getLockEventFromUnockEvent(unlockType));
		log.info("CustomerId:{}, unlockGrid, lockGrid:{}", customerId, lockGrid);

		if (!CollectionUtils.isEmpty(lockGrid)) {
			lockGrid.forEach(this::archiveLockingEvent);
			lockGridRepository.deleteAll(lockGrid);
		}

		log.info("CustomerId:{}, unlockGrid completed", customerId);
		ProfileLock newProfileStatus = getProfileStatus(null, requestId, customerId, newKycStatus, unlockType);
		// CR121 changes
		if (!oldProfileStatus.equals(newProfileStatus)) {
			log.info("RequestId:{}, customerId : {},AML hit with new profile status :: {} Started", requestId,
					customerId, newProfileStatus);
			amlCallService.sendStatusChangeAmlNotification(request, requestId, customerId, newProfileStatus.name());
			log.info("RequestId:{}, customerId : {},AML hit with new profile status :: {} Ended", requestId,
					customerId, newProfileStatus);
		}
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
	
	public ProfileLock getProfileStatus(String api, Long requestId, Long customerId, KycStatus kycStatus, LockEventType lockEventType) {
	    try {
	        log.info(ApplicationConstants.LOG_PREFIX + " getProfileStatus method STARTED! lockEventType : {}", api, requestId, customerId, lockEventType);
	        ProfileLock profileStatus = ProfileLock.ACTIVE;
	        CustomerProfile customerProfile = customerProfileRepository.findByCustomerId(customerId);
	        
	        if (customerProfile == null || Boolean.TRUE.equals(customerProfile.getIsDeleted())) {
	            return ProfileLock.DEREGISTERED;
	        }
	        
	        if (kycStatus == null) {
	            CustomerKyc kycInstance = customerKycRepository.findFirstByCustomerIdOrderByCreationDateTimeDesc(customerId);
	            if (kycInstance != null && KycStatus.PENDING.equals(kycInstance.getKycStatus())) {
	                profileStatus = ProfileLock.INACTIVE_KYCPENDING;
	            }
	        } else if (KycStatus.PENDING.equals(kycStatus)) {
	            profileStatus = ProfileLock.INACTIVE_KYCPENDING;
	        }

	        List<LockingGrid> lockList = lockGridRepository.findAllByCustomerIdOrderByCreationTimestampDesc(customerId);
	        for (LockingGrid grid : lockList) {
	            if (grid.getProfileLock() != null && grid.getProfileLock() != ProfileLock.ACTIVE) {
	                profileStatus = grid.getProfileLock();
	                break;
	            }
	        }
	        
	        log.info(ApplicationConstants.LOG_PREFIX + " Profile final status :: {}", api, requestId, customerId, profileStatus);
	        return profileStatus;
	    } catch (Exception e) {
	        log.error(ApplicationConstants.LOG_PREFIX + ", Errors while processing getProfileStatus method. Exception {}", api, requestId, customerId, e.getMessage());
	        return null;
	    }
	}

}
