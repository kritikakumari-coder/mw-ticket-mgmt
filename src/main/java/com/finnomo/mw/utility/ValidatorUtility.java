package com.finnomo.mw.utility;

import java.util.Collection;

import org.springframework.util.CollectionUtils;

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

		if (object instanceof Collection) {
			Collection<?> collection = (Collection) object;
			if (CollectionUtils.isEmpty(collection)) {
				log.info("collection is Empty: {}");
				throw new ValidationException(statusCode, args);
			}
		}
	}

	public static void isNotNull(Object object, int statusCode) {
		isNotNull(object, statusCode, null);
	}

}
