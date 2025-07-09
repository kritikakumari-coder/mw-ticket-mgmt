package com.finnomo.mw.utility;

import java.util.Collection;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.exception.ValidationException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ValidatorUtility {

	private ValidatorUtility() {
	}

	public static void isNull(Object object, int statusCode, Object[] args) {
		if (object != null) {
			log.info("object is not null: {}", object);
			throw new ValidationException(statusCode, args);
		}
	}

	public static void isNull(Object object, int statusCode) {
		isNull(object, statusCode, null);
	}

	public static void isNotNull(Object object, int statusCode, Object[] args) {
		if (object == null) {
			log.info("object is null: {}");
			throw new ValidationException(statusCode, args);
		}
	}

	public static void isNotNull(Object object, int statusCode) {
		isNotNull(object, statusCode, null);
	}

	public static void isNotBlank(String value, int statusCode, Object[] args) {
		if (StringUtils.isBlank(value)) {
			log.info("value is blank: {}");
			throw new ValidationException(statusCode, args);
		}
	}

	public static void isNotBlank(String value, int statusCode) {
		isNotBlank(value, statusCode, null);
	}

	public static boolean isPendingStatus(String status) {
		return StringUtils.isBlank(status) || status.toUpperCase().contains(ApplicationConstants.PENDING_STATUS);
	}

	public static void isNotEmpty(Collection<?> collection, int statusCode) {
		isNotEmpty(collection, statusCode, null);
	}

	public static void isNotEmpty(Collection<?> collection, int statusCode, Object[] args) {
		if (CollectionUtils.isEmpty(collection)) {
			log.info("collection is empty :");
			throw new ValidationException(statusCode, args);
		}
	}

	public static boolean isNotNullAndEmpty(Object obj) {
		return obj != null && !obj.toString().isEmpty();
	}

}
