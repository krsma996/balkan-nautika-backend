package com.balkan.nautical.systems.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.balkan.nautical.systems.errors.RestError;
import com.balkan.nautical.systems.utils.BalkanNautikaMessageSourceAccessor;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@RestControllerAdvice
@Log4j2
@RequiredArgsConstructor
public class RestExceptionHandler {

	private final BalkanNautikaMessageSourceAccessor messageSourceAccessor;

	@ExceptionHandler(AuthenticationException.class)
	public ResponseEntity<RestError> handleAuthentication(AuthenticationException ex) {
		log.warn("Authentication failed: {}", ex.getMessage());
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
							 .body(new RestError("Unauthorized", "Authentication is required."));
	};

	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<RestError> handleAccessDenied(AccessDeniedException ex) {
		log.warn("Access denied: {}", ex.getMessage());
		return ResponseEntity.status(HttpStatus.FORBIDDEN)
				             .body(new RestError("Forbidden", "You do not have permission for this action."));
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<RestError> handleUnexpected(Exception ex) {
		log.error("Unexpected error", ex);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
							 .body(new RestError("Internal error", "Something went wrong."));
	}

};
