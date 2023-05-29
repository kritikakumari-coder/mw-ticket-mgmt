package com.finnomo.mw.service.impl;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections.MapUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.CustomerRFIFields;
import com.finnomo.mw.core.model.CustomerRFIFields.RFIField;
import com.finnomo.mw.core.repo.CustomerRFIFieldsRepository;
import com.finnomo.mw.dto.AMLRequestDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.enums.ActionType;
import com.finnomo.mw.utility.Utility;

import lombok.extern.slf4j.Slf4j;

/**
 * @author sagar.kalra
 */

@Service
@Slf4j
public class RfiService {

	@Autowired
	private CustomerRFIFieldsRepository customerRFIFieldsRepository;

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Autowired
	private AmlService amlService;

	public ResponseDTO updateRfi(HttpServletRequest request, Long id, Map<RFIField, String> map,
			ActionType actionType) {

		if (MapUtils.isEmpty(map)) {
			log.info("no update is required, since map is empty for id: {}", id);
			return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
		}

		log.info("updating rfi for: {}, fields: {}", id, map);
		List<CustomerRFIFields> customerRFIFields = customerRFIFieldsRepository
				.findAllByCustomerIdAndIsActiveAndRfiFieldNameIn(id, Boolean.TRUE, map.keySet());
		log.info("customerRFIFields for id: {}", id);

		for (CustomerRFIFields field : customerRFIFields) {
			if (map.containsKey(field.getRfiFieldName())) {
				log.info("updating: {} for: {}", field.getRfiFieldName(), id);
				field.setRfiFieldValue(map.get(field.getRfiFieldName()));
			}
		}

		log.info("saving all fields for: {}", id);
		customerRFIFieldsRepository.saveAll(customerRFIFields);
		log.info("saved all fields for: {}", id);

		if (actionType != null) {
			AMLRequestDTO amlRequestDTO = AMLRequestDTO.builder().channel(Utility.getChannel(request)).customerId(id)
					.requestId(123456787654l).thirdPartyAction(actionType).build();
			amlService.sendAmlRequest(amlRequestDTO);
		}
		return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
	}

}
