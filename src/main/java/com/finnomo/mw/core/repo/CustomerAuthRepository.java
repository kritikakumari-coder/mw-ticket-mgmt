package com.finnomo.mw.core.repo;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.dto.CustomerAuth;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

@Service
public class CustomerAuthRepository {

	@Autowired
	private WebClientUtility webClient;

	public static final String CUSTOMER_ID = "customerId";
	public static final String USER_DETAIL_ID = "userDetailId";
	public static final String IS_ENABLED = "isEnabled";
	public static final String FAILED_ATTEMPT_COUNTER = "failedAttemptCounter";
	public static final String TEMP_LOCK_TIME = "tempLockTimeStamp";
	public static final String TEMP_LOCK_COUNT = "tempLockCounter";
	public static final String PERM_LOCK_TIME = "permanentLockTimeStamp";
	public static final String ACC_LOCK_TYPE = "accountLockType";
	public static final String LAST_LOGIN_TIME = "customerLastLoginDateTime";
	public static final String DEVICE_ID = "deviceId";
	public static final String CUSTOMER_DEVICE_ID = "customerDeviceId";

	public CustomerAuth findByUserDetailId(Long userDetailId) {
		List<SearchCriteria> criterias = Arrays
				.asList(new SearchCriteria(USER_DETAIL_ID, userDetailId, SearchOperation.EQUAL));

		ResponseDTO responseDTO = webClient.getDataFromCoreWithCriteria(CoreConstants.CUSTOMER_AUTH, criterias, null);

		return webClient.getFirstInstance(responseDTO, CustomerAuth.class);
	}

	public CustomerAuth update(Map<String, Object> map, Long customerAuthId) {

		if (map.isEmpty()) {
			return null;
		}
		return webClient.updateCore(CoreConstants.CUSTOMER_AUTH + customerAuthId, map,CustomerAuth.class);

	}

	public CustomerAuth save(CustomerAuth customerAuth) {
		return webClient.saveCore(CoreConstants.CUSTOMER_AUTH, customerAuth, CustomerAuth.class);
	}

	public List<CustomerAuth> findAllByCustomerId(String customerId) {
        List<SearchCriteria> criterias = Arrays.asList(new SearchCriteria(CUSTOMER_ID, customerId, SearchOperation.EQUAL),
                new SearchCriteria(ApplicationConstants.IS_DELETED, false, SearchOperation.EQUAL));
        ResponseDTO responseDTO = webClient.getDataFromCoreWithCriteria(CoreConstants.CUSTOMER_AUTH, criterias, null);
        List<CustomerAuth> authData = webClient.getInstances(responseDTO, CustomerAuth.class);
        if(authData == null || authData.isEmpty())
            return null;

        return authData;
        
    }

	public List<CustomerAuth> findAllByUserDetailIdIn(List<Long> userDetailIds) {
		List<SearchCriteria> criterias = Arrays.asList(
				new SearchCriteria(USER_DETAIL_ID, userDetailIds, SearchOperation.IN),
				new SearchCriteria(ApplicationConstants.IS_DELETED, false, SearchOperation.EQUAL));
		ResponseDTO responseDTO = webClient.getDataFromCoreWithCriteria(CoreConstants.CUSTOMER_AUTH, criterias, null);
		return webClient.getInstances(responseDTO, CustomerAuth.class);
	}
}
