package com.finnomo.mw.core.repo;

import static com.finnomo.mw.utility.SearchCriteria.SearchOperation.EQUAL;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.core.model.RolesAccessMapping;
import com.finnomo.mw.core.model.RolesAccessMapping.TicketStatus;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.SearchCriteria;
import com.finnomo.mw.utility.WebClientUtility;

@Service
public class RolesAccessMappingRepository {

	@Autowired
	private WebClientUtility webClient;
	private static final String URL = CoreConstants.ROLE_ACCESS_MAPPING;
	private static final Class<RolesAccessMapping> CLASS = RolesAccessMapping.class;

	public static final String ORGANIZATION_CODE = "organizationCode";
	public static final String TICKET_STATUS = "ticketStatus";

	public RolesAccessMapping findByOrganizationCodeAndTicketStatus(Long organizationCode, TicketStatus ticketStatus) {
		List<SearchCriteria> criterias = Arrays.asList(new SearchCriteria(ORGANIZATION_CODE, organizationCode, EQUAL),
				new SearchCriteria(TICKET_STATUS, ticketStatus, EQUAL));

		ResponseDTO responseDTO = webClient.getDataFromCoreWithCriteria(URL, criterias, null);
		return webClient.getFirstInstance(responseDTO, CLASS);
	}

	public RolesAccessMapping findByOrganizationCodeAndIsActive(Long organizationCode, Boolean isActive) {
		List<SearchCriteria> criterias = Arrays.asList(new SearchCriteria(ORGANIZATION_CODE, organizationCode, EQUAL),
				new SearchCriteria(ApplicationConstants.IS_ACTIVE, isActive, EQUAL));

		ResponseDTO responseDTO = webClient.getDataFromCoreWithCriteria(URL, criterias, null);
		return webClient.getFirstInstance(responseDTO, CLASS);
	}

	public RolesAccessMapping save(RolesAccessMapping rolesAccessMapping) {
		return webClient.saveCore(URL, rolesAccessMapping, CLASS);
	}

}
