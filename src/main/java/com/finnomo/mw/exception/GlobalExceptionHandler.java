package com.finnomo.mw.exception;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;

import lombok.extern.slf4j.Slf4j;

/**
 * @author sagar.kalra
 */
@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@ExceptionHandler(value = ValidationException.class)
	public ResponseEntity<ResponseDTO> handleValidationException(ValidationException e) {
		log.info("Validation Exception: {}", e.getCode());
		ResponseDTO responseDTO = responseDTOBuilder.build(e.getCode(), e.getData(), e.getArgs());
		return new ResponseEntity<>(responseDTO, HttpStatus.OK);
	}

	@ExceptionHandler(value = WebClientException.class)
	public ResponseEntity<ResponseDTO> handleWebClientException(WebClientException e) {
		log.info("WebClientException: {}", e.getMessage());
		ResponseDTO responseDTO = responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE, e.getMessage());
		return new ResponseEntity<>(responseDTO, HttpStatus.OK);
	}

	@ExceptionHandler(value = Exception.class)
	public ResponseEntity<ResponseDTO> handleGenericException(Exception e) {
		log.info("Exception: {}", e.getMessage());
		ResponseDTO responseDTO = responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE, e.getMessage());
		return new ResponseEntity<>(responseDTO, HttpStatus.OK);
	}
}
