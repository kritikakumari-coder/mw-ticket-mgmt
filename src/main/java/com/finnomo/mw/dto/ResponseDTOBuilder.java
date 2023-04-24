package com.finnomo.mw.dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.utility.CoreUtil;

@Component
public class ResponseDTOBuilder {

	@Autowired
	private CoreUtil coreUtil;
	public static final String DD_MM_YYYY_HH_MM_SS_AA = "dd-MM-yyyy hh:mm:ss aa";

	public static final String DD_MM_YYYY = "dd-MM-yyyy";

	public ResponseDTO build(int statusCode) {
		ResponseDTO resp = new ResponseDTO();
		resp.setStatusCode(statusCode);
		resp.setMessage(coreUtil.getResponseMessage(statusCode));
		resp.setStatus(getResponseStatus(statusCode));
		return resp;
	}

	public ResponseDTO build(int statusCode, String message) {
		ResponseDTO resp = new ResponseDTO();
		resp.setStatusCode(statusCode);
		resp.setMessage(message);
		resp.setStatus(getResponseStatus(statusCode));
		return resp;
	}

	public ResponseDTO build(int statusCode, Object data) {
		ResponseDTO resp = new ResponseDTO();
		resp.setStatusCode(statusCode);
		resp.setMessage(coreUtil.getResponseMessage(statusCode));
		resp.setData(data);
		resp.setStatus(getResponseStatus(statusCode));
		return resp;
	}

	public ResponseDTO build(int statusCode, Object[] args) {
		ResponseDTO resp = new ResponseDTO();
		resp.setStatusCode(statusCode);
		resp.setMessage(coreUtil.getResponseMessage(statusCode, args));
		resp.setStatus(getResponseStatus(statusCode));
		return resp;
	}

	public ResponseDTO build(int statusCode, Object data, Object[] args) {
		ResponseDTO resp = new ResponseDTO();
		resp.setStatusCode(statusCode);
		resp.setMessage(coreUtil.getResponseMessage(statusCode, args));
		resp.setData(data);
		resp.setStatus(getResponseStatus(statusCode));

		return resp;
	}

	private String getResponseStatus(int statusCode) {
		if (statusCode >= ResponseCodeConstants.SUCCESS_CODE) {
			return ResponseCodeConstants.SUCCESS_STATUS;
		} else {
			return ResponseCodeConstants.FAILURE_STATUS;
		}
	}

}
