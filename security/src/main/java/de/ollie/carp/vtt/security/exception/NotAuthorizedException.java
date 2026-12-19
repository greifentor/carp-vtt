package de.ollie.carp.vtt.security.exception;

public class NotAuthorizedException extends RuntimeException {

	public NotAuthorizedException(String message) {
		super(message);
	}
}
