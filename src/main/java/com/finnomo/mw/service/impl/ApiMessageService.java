package com.finnomo.mw.service.impl;

import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.NoSuchMessageException;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.LocaleResolver;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.service.MessageService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ApiMessageService implements MessageService {

	@Autowired
	MessageSource messageSource;

	@Autowired
	LocaleResolver localeResolver;

	public String getMessage(String code, Object[] args, HttpServletRequest request) {
		try {
			Locale locale = localeResolver.resolveLocale(request);
			return callMessageSource(code, args, locale);
		} catch (Exception e) {
			log.error("Exception in getting locale from request {}", e.getMessage());
			return null;
		}

	}

	public String getMessage(String code, HttpServletRequest request) {
		try {
			Locale locale = localeResolver.resolveLocale(request);
			return callMessageSource(code, null, locale);
		} catch (Exception e) {
			log.error("Exception in getting locale from request {}", e.getMessage());
			return null;
		}
	}

	public String getMessage(String code, Object[] args) {
		try {
			Locale locale = LocaleContextHolder.getLocale();
			return callMessageSource(code, args, locale);
		} catch (Exception e) {
			log.error(ApplicationConstants.EXCEPTION_IN_GETTING_LOCALE_FROM_LOCALE_CONTEXT_HOLDER, e.getMessage());
			return null;
		}
	}

	public String getMessage(String code, Object[] args, Locale locale) {
		try {
			return callMessageSource(code, args, locale);
		} catch (Exception e) {
			log.error(ApplicationConstants.EXCEPTION_IN_GETTING_LOCALE_FROM_LOCALE_CONTEXT_HOLDER, e.getMessage());
			return null;
		}
	}

	public String getMessage(String code) {
		try {
			Locale locale = LocaleContextHolder.getLocale();
			return callMessageSource(code, null, locale);
		} catch (Exception e) {
			log.error(ApplicationConstants.EXCEPTION_IN_GETTING_LOCALE_FROM_LOCALE_CONTEXT_HOLDER, e.getMessage());
			return null;
		}
	}

	private String callMessageSource(String code, Object[] args, Locale locale) {
		try {
			return messageSource.getMessage(code, args, locale);
		} catch (NoSuchMessageException e) {
			log.error("NoSuchMessageException - {}", e.getMessage());
			return null;
		}
	}

}
