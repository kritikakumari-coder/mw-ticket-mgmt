package com.finnomo.mw.mw.repo;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.model.OrgCommission;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

@Component
public class OrgCommissionRepository {

	@Autowired
	private WebClientUtility webClient;

	public static final String ORG_CODE = "orgCode";

	private static final String ORG_COMMISSION = "/org-commission/";

	public List<OrgCommission> findAllByOrgCode(String orgCode) {

		List<SearchCriteria> criterias = Arrays
				.asList(new SearchCriteria(ORG_CODE, orgCode, SearchOperation.EQUAL));

		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(ORG_COMMISSION, criterias,
				null);

		return webClient.getInstances(responseDto, OrgCommission.class);

	}
	
	public OrgCommission findByOrgCode(String orgCode) {

		List<SearchCriteria> criterias = Arrays
				.asList(new SearchCriteria(ORG_CODE, orgCode, SearchOperation.EQUAL));

		ResponseDTO responseDto = webClient.getDataFromCoreWithCriteria(ORG_COMMISSION, criterias,
				null);

		return webClient.getFirstInstance(responseDto, OrgCommission.class);

	}
	public ResponseDTO delete(Long id) {
		return webClient.deleteCore(ORG_COMMISSION + id);
		
	}
}
