package com.finnomo.mw.service;

import javax.servlet.http.HttpServletRequest;

public interface MessageService {
	String getMessage(String code, Object[] args, HttpServletRequest request);

	String getMessage(String code, HttpServletRequest request);

	String getMessage(String code, Object... args);

	String getMessage(String code);

}
