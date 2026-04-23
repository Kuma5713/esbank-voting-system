package com.esun.voting.aop;

public class BusinessException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	
	private Integer code;

	public BusinessException(Integer code, String message) {
		super(message);
		this.code = code;
	}

	public Integer getCode() {
		return code;
	}
	
}
