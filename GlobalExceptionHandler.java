package com.m2m.exception;

	import org.springframework.dao.DataIntegrityViolationException;
	import org.springframework.http.HttpStatus;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.MethodArgumentNotValidException;
	import org.springframework.web.bind.annotation.ExceptionHandler;
	import org.springframework.web.bind.annotation.RestControllerAdvice;

	import java.util.stream.Collectors;

	@RestControllerAdvice
	public class GlobalExceptionHandler {
	    @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex) {
	        String msg = ex.getBindingResult().getFieldErrors().stream()
	                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
	                .collect(Collectors.joining(", "));
	        return ResponseEntity.badRequest().body(new ErrorResponse(HttpStatus.BAD_REQUEST.value(), msg));
	    }

	    @ExceptionHandler(DataIntegrityViolationException.class)
	    public ResponseEntity<?> handleDB(DataIntegrityViolationException ex) {
	        String msg = ex.getRootCause() != null ? ex.getRootCause().getMessage() : ex.getMessage();
	        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ErrorResponse(HttpStatus.CONFLICT.value(), "Data error: " + msg));
	    }

	    @ExceptionHandler(RuntimeException.class)
	    public ResponseEntity<?> handleRuntime(RuntimeException ex) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage()));
	    }

	    static record ErrorResponse(int status, String message) {}
	}


