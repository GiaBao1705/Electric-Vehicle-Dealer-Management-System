package org.evm.exception;

import lombok.extern.slf4j.Slf4j;
import org.evm.lib.api.ApiResponse;
import org.evm.lib.api.Responses;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({
            AuthException.class,
            AuthenticationException.class,
            BadCredentialsException.class,
    })
    public ResponseEntity<ApiResponse<Object>> handleAuthenticationException(AuthenticationException ex) {
        return Responses.withStatus(HttpStatus.UNAUTHORIZED)
                .success(false)
                .message(ex.getMessage())
                .build();
    }

    @ExceptionHandler({
            AuthorizationDeniedException.class,
    })
    public ResponseEntity<ApiResponse<Object>> handleAuthorizationDeniedException(AuthorizationDeniedException ex) {
        return Responses.withStatus(HttpStatus.FORBIDDEN)
                .success(false)
                .message(ex.getMessage())
                .build();
    }

    /**
     * Handle custom ValidationException
     */
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleValidationException(ValidationException ex) {
        Map<String, String> errors = ex.getErrors();
        String message = ex.getMessage();

        if (errors.isEmpty()) {
            return Responses.<Map<String, String>>withStatus(HttpStatus.BAD_REQUEST)
                    .message(message)
                    .success(false)
                    .body(null);
        }

        return Responses.<Map<String, String>>withStatus(HttpStatus.BAD_REQUEST)
                .message(message)
                .success(false)
                .body(errors);
    }

    /**
     * Handle Spring's @Valid annotation validation errors
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult()
                .getAllErrors()
                .forEach(error -> {
                    String fieldName = ((FieldError) error).getField();
                    String errorMessage = error.getDefaultMessage();
                    errors.put(fieldName, errorMessage);
                });

        return Responses.<Map<String, String>>withStatus(HttpStatus.BAD_REQUEST)
                .message("Validation failed")
                .success(false)
                .body(errors);
    }

    /**
     * Handle type mismatch errors (e.g., passing string when number expected)
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiResponse<Void>> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String message = String.format("Invalid value for parameter '%s': expected type %s",
                ex.getName(),
                ex.getRequiredType() != null ? ex.getRequiredType().getSimpleName() : "unknown");

        return Responses.<Void>withStatus(HttpStatus.BAD_REQUEST)
                .message(message)
                .success(false)
                .build();
    }

    /**
     * Handle malformed JSON errors
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Void>> handleHttpMessageNotReadable(HttpMessageNotReadableException ex) {
        return Responses.<Void>withStatus(HttpStatus.BAD_REQUEST)
                .message("Malformed JSON request")
                .success(false)
                .build();
    }

    /**
     * Handle illegal argument exceptions
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Void>> handleIllegalArgument(IllegalArgumentException ex) {
        return Responses.<Void>withStatus(HttpStatus.BAD_REQUEST)
                .message(ex.getMessage())
                .success(false)
                .build();
    }


    /**
     * Handle runtime exceptions (business logic errors)
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse<Void>> handleRuntimeException(RuntimeException ex) {
        log.warn("Runtime exception: {}", ex.getMessage());

        return Responses.<Void>withStatus(HttpStatus.BAD_REQUEST)
                .message(ex.getMessage())
                .success(false)
                .build();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGeneralException(Exception ex) {
        log.error("Unhandled exception occurred", ex);

        return Responses.<Void>withStatus(HttpStatus.INTERNAL_SERVER_ERROR)
                .message("An unexpected error occurred")
                .success(false)
                .build();
    }
}
