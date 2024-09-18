package com.finnomo.mw.exception;

import lombok.Getter;

/**
 * @author sagar.kalra
 */

@Getter
public class ValidationException extends RuntimeException {

	private static final long serialVersionUID = -6075603800375875443L;
	private final int code;
	private Object data;
	private Object[] args;

	public ValidationException(int code) {
		this.code = code;
	}

	public ValidationException(int code, Object data) {
		this(code);
		this.data = data;
	}

	public ValidationException(int code, Object[] args) {
		this(code);
		this.args = args;
	}

	public ValidationException(int code, Object data, Object[] args) {
		this(code, data);
		this.args = args;
	}

}
