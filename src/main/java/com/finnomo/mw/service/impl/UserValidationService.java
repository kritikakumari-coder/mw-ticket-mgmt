package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.CustomerMasterDataObject;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.UserValidationDto;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;

/**
 * @author sagar.kalra
 */

@Service
@Slf4j
public class UserValidationService {

	@Autowired
	private WebClientUtility webClient;

	@Value("${core.velocity.url}")
	private String coreVelocityBaseUrl;

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	private static final String USER = "/user";
	private static final String VALIDATION = "/validation";
	private static final String VELOCITY = "/velocity";
	private static final String CHECK = "/check";

	public ResponseDTO userValidation(HttpServletRequest request, @Valid UserValidationDto userValidationDto) {
		try {
			log.info("userValidation started request: {}", userValidationDto);
			ResponseDTO responseDTO = webClient.callCorePost(coreVelocityBaseUrl.concat(USER).concat(VALIDATION),
					userValidationDto, null);
			if (responseDTO.getStatusCode() < ResponseCodeConstants.SUCCESS_CODE) {
				log.error("User did not pass validation: {}, {}", userValidationDto.getIdentifier(),
						responseDTO.getMessage());
				return responseDTO;
			}
			log.info("user Validation passed: {}", userValidationDto);
			responseDTO = webClient.callCorePost(coreVelocityBaseUrl.concat(USER).concat(VELOCITY).concat(CHECK),
					userValidationDto, null);
			log.info("Velocity API response : {}", responseDTO);
			if (responseDTO.getStatusCode() < ResponseCodeConstants.SUCCESS_CODE) {
				log.error("User did not Velocity Checks: {}, {}", userValidationDto.getIdentifier(),
						responseDTO.getMessage());
				return responseDTO;
			}
			log.info("user velocity Checks passed: {}", userValidationDto);

			responseDTO.setData(webClient.getFirstInstance(responseDTO, CustomerMasterDataObject.class));
			return responseDTO;

		} catch (Exception e) {
			log.error("Error in userValidation: {}, {}", e.getMessage(), ExceptionUtils.getStackTrace(e));
			return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE, e.getMessage());
		}
	}

}
