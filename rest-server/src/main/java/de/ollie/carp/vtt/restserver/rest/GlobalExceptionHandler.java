package de.ollie.carp.vtt.restserver.rest;

import de.ollie.carp.vtt.security.exception.NotAuthorizedException;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	public record ErrorResponse(int status, String message, Instant timestamp) {}

	@ExceptionHandler(NoSuchElementException.class)
	public ResponseEntity<ErrorResponse> handleNotFound(NoSuchElementException ex) {
		logException(ex);
		ErrorResponse body = new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage(), Instant.now());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
	}

	private void logException(Exception e) {
		e.printStackTrace();
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ErrorResponse> handleBadRequest(IllegalArgumentException ex) {
		logException(ex);
		ErrorResponse body = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), ex.getMessage(), Instant.now());
		return ResponseEntity.badRequest().body(body);
	}

	@ExceptionHandler(NotAuthorizedException.class)
	public ResponseEntity<ErrorResponse> notAuthorized(NotAuthorizedException ex) {
		logException(ex);
		ErrorResponse body = new ErrorResponse(HttpStatus.FORBIDDEN.value(), ex.getMessage(), Instant.now());
		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(body);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGeneric(Exception ex) {
		logException(ex);
		ErrorResponse body = new ErrorResponse(
			HttpStatus.INTERNAL_SERVER_ERROR.value(),
			"Unexpected error: " + ex.getMessage(),
			Instant.now()
		);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
	}
}
