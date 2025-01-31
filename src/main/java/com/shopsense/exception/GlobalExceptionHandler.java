package com.shopsense.exception;

import java.util.HashMap;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@ControllerAdvice
@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(Exception.class)
	public ResponseEntity<HashMap<String, String>> handleAllException(Exception e) {
		HashMap<String, String> m = new HashMap<>();
		m.put("status", "error");
		m.put("message", e.getMessage());
		return new ResponseEntity<HashMap<String, String>>(m, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	@ExceptionHandler(TokenExpiredException.class)
	public ResponseEntity<HashMap<String, String>> handleExpiredJwtException(TokenExpiredException e) {
		HashMap<String, String> m = new HashMap<>();
		m.put("status", "error");
		m.put("message", e.getMessage());
		m.put("stackTrace", e.getStackTrace().toString());
		return new ResponseEntity<HashMap<String, String>>(m, HttpStatus.UNAUTHORIZED);
	}
	@ExceptionHandler(SignatureException.class)
	public ResponseEntity<HashMap<String, String>> handleInvalidJwtException(SignatureException e) {
		HashMap<String, String> m = new HashMap<>();
		m.put("status", "error");
		m.put("message", e.getMessage());
		m.put("stackTrace", e.getStackTrace().toString());
		return new ResponseEntity<HashMap<String, String>>(m, HttpStatus.UNAUTHORIZED);
	}
}
