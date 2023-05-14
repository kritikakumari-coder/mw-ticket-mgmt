package com.finnomo.mw.utility;

import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class CoreUtil {

	@Autowired
	private MessageSource messageSource;

	public String getResponseMessage(int statusCode, Object... data) {
		try {
			Locale locale = LocaleContextHolder.getLocale();
			String code = String.valueOf(statusCode);
			return messageSource.getMessage(code, data, locale);
		} catch (Exception e) {
			log.error("NoSuchMessageException - {}", e.getMessage());
		}
		return String.valueOf(statusCode);
	}
}