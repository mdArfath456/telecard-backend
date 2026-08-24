package com.card.TeleCard.EXCEPTION;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<?> handleIllegalArgument(IllegalArgumentException exception) {

		Map<String, Object> response = new HashMap<>();

		response.put("success", false);
		response.put("message", exception.getMessage());
		response.put("timestamp", LocalDateTime.now());

		return ResponseEntity.badRequest().body(response);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> handleValidation(MethodArgumentNotValidException exception) {

		Map<String, String> errors = new HashMap<>();

		for (FieldError error : exception.getBindingResult().getFieldErrors()) {

			errors.put(error.getField(), error.getDefaultMessage());
		}

		Map<String, Object> response = new HashMap<>();

		response.put("success", false);
		response.put("message", "Validation failed");
		response.put("errors", errors);
		response.put("timestamp", LocalDateTime.now());

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handleGeneral(Exception exception) {

		Map<String, Object> response = new HashMap<>();

		response.put("success", false);
		response.put("message", "Something went wrong");
		response.put("timestamp", LocalDateTime.now());

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	}
}