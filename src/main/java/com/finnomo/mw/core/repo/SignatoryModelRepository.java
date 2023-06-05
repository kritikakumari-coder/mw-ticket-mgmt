package com.finnomo.mw.core.repo;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.core.model.SignatoryModel;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

/**
 * @author sagar.kalra
 */
@Service
public class SignatoryModelRepository {

	@Autowired
	private WebClientUtility webClient;

	private static final String URL = CoreConstants.SIGNATORY_MODEL;
	private static final Class<SignatoryModel> CLASS = SignatoryModel.class;

	private static final String ID = "id";

	public SignatoryModel findById(Long id) {
		List<SearchCriteria> criterias = Arrays.asList(new SearchCriteria(ID, id, SearchOperation.EQUAL));

		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(URL, criterias, null);

		return webClient.getFirstInstance(responseDto, CLASS);
	}

}
