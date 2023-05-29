package com.finnomo.mw.core.repo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.core.model.CustomerImageMapping;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.WebClientUtility;

/**
 * @author sagar.kalra
 */

@Service
public class CustomerImageMappingRepository {

	@Autowired
	private WebClientUtility webClient;
	private static final String URL = CoreConstants.CUSTOMER_IMAGE_MAPPING;

	public ResponseDTO save(List<CustomerImageMapping> customerImagesList) {
		return webClient.saveCore(URL, customerImagesList);
	}

}