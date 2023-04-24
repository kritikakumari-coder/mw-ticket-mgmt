package com.finnomo.mw.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@JsonInclude(value = Include.NON_NULL)
@Getter
@Setter
@ToString
public class ResponseDTO {

	private String status;
	@JsonProperty(value = "messageCode")
	private Integer statusCode;
	private Object data;
	private String message;
	private Object pageData;

	protected ResponseDTO() {
	}

}