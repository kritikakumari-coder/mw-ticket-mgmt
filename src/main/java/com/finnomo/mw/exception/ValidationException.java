package com.finnomo.mw.exception;

import lombok.Getter;

/**
 * @author sagar.kalra
 */

@Getter
public class ValidationException extends RuntimeException {

	private static final long serialVersionUID = -6075603800375875443L;
	private final int code;
	private final transient Object data;
	private final transient Object[] args;

	public ValidationException(int code) {
		this(code, null, null);
	}

	public ValidationException(int code, Object data) {
		this(code, data, null);
	}

	public ValidationException(int code, Object[] args) {
		this(code, null, args);
	}

	public ValidationException(int code, Object data, Object[] args) {
		this.code = code;
		this.data = data;
		this.args = args;
	}

}
