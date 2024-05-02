package com.finnomo.mw.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;


@RestController
@Slf4j
public class TestController {

    @Autowired
	private WebClientUtility webClient;

    @GetMapping("/transactionId/generate")
	public ResponseEntity<Object> getTransactionId(){
		String transactionId = webClient.getTransactionId();
		log.info("Transaction Id generated: "+transactionId);
		ResponseDTO res =  ResponseDTO.builder().data(transactionId).statusCode(ResponseCodeConstants.SUCCESS_CODE).build();
		return new ResponseEntity<>(res, HttpStatus.OK);
	}
    
}
