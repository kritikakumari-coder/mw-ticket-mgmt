package com.finnomo.mw.core.repo;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.MapUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.core.model.OrganizationBeneficiaryBank;
import com.finnomo.mw.core.model.OrganizationBeneficiaryBank.OrganizationSubAccountType;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.SearchCriteria.SearchOperation;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OrganizationBankRepository {

	@Autowired
	private WebClientUtility webClient;

	private static final String URL = CoreConstants.ORGANIZATION_BANK;
	private static final Class<OrganizationBeneficiaryBank> CLASS = OrganizationBeneficiaryBank.class;
	public static final String ORGANIZATION_CODE = "organizationCode";
	public static final String IS_ACTIVE = "isActive";
	public static final String ORGANIZATION_SUB_ACCOUNT_TYPE = "organizationSubAccountType";

	public OrganizationBeneficiaryBank findFirstByOrganisationCodeAndIsActiveAndOrganisationSubAccountType(
			Long customerId, boolean value, OrganizationSubAccountType organisationSubAccountType) {

		List<SearchCriteria> criterias = Arrays.asList(
				new SearchCriteria(ORGANIZATION_CODE, customerId, SearchOperation.EQUAL),
				new SearchCriteria(IS_ACTIVE, value, SearchOperation.EQUAL),
				new SearchCriteria(ORGANIZATION_SUB_ACCOUNT_TYPE, organisationSubAccountType, SearchOperation.EQUAL));

		ResponseDTO responseDTO = webClient.getDataFromCoreWithCriteria(URL, criterias, null);

		return webClient.getFirstInstance(responseDTO, CLASS);
	}

	public OrganizationBeneficiaryBank save(OrganizationBeneficiaryBank organisationBeneficiaryBank) {
		return webClient.saveCore(URL, organisationBeneficiaryBank, CLASS);
	}

	public OrganizationBeneficiaryBank update(OrganizationBeneficiaryBank organizationBeneficiaryBank,
			Map<String, Object> orgBankUpdates) {
		if (MapUtils.isEmpty(orgBankUpdates)) {
			log.info("map is empty so no updates");
			return organizationBeneficiaryBank;
		}
		return webClient.updateCore(URL + organizationBeneficiaryBank.getOrganizationBeneficiaryId(), orgBankUpdates,
				CLASS);
	}

}
