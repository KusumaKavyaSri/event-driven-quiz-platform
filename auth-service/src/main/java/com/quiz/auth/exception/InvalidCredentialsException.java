package com.quiz.auth.exception;

public class InvalidCredentialsException extends RuntimeException {
	
	private static final long serialVersionUID = -2076063987768210815L;

	public InvalidCredentialsException(String message) {
		super(message);
	}
}