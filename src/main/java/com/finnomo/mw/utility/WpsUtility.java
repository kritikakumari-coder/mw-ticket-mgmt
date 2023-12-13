/**
 * 
 */
package com.finnomo.mw.utility;

import java.util.Arrays;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.finnomo.mw.constants.APIConstants;
import com.finnomo.mw.dto.ManualWpsSubmitReqDTO;
import com.finnomo.mw.dto.ResponseDTO;

import lombok.extern.slf4j.Slf4j;

/**
 * @author shiv1.pandey
 *
 */
@Component
@Slf4j
public class WpsUtility {

	@Value("${registration.url}")
	String registrationUrl;

	public void manualWpsSubmit(HttpServletRequest request, ManualWpsSubmitReqDTO manualWpsSubmitReqDTO) {
		Long requestId=Utility.getRequestId(request);
		try
		{
			log.info("Inside WpsUtility's manualWpsSubmit with requestId : {} and ManualWpsSubmitReqDTO : {]",requestId,manualWpsSubmitReqDTO);
			RestTemplate restTemplate = new RestTemplate();
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
			headers.add("Channel", "WEB");
			HttpEntity<Object> entity = new HttpEntity<>(manualWpsSubmitReqDTO, headers);
			String url = registrationUrl + APIConstants.API_VERSIONING +  APIConstants.API_WEB_VERSIONING + APIConstants.MANUAL_WPS_SUBMIT ;
			log.info("Hitiing registration's manualWpsSubmit with url : {} and request : {}", url,entity);
			ResponseEntity<ResponseDTO> responseEntity = restTemplate.postForEntity(url, entity, ResponseDTO.class);
			log.info("response from registration's manualWpsSubmit : {}", responseEntity);
		}
		catch(Exception e)
		{
			log.info("Inside WpsUtility's manualWpsSubmit with requestId : {} and ManualWpsSubmitReqDTO : {}. Exception occurred : {}",requestId,manualWpsSubmitReqDTO,e.getMessage());

		}

	}

}
