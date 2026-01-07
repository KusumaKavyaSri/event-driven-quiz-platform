package com.quiz.auth.exception;

public class UserAlreadyExistsException extends RuntimeException {

	private static final long serialVersionUID = -5193052174475678803L;

	public UserAlreadyExistsException(String message) {
		super(message);
	}
}
