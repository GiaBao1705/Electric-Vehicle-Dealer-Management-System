package org.evm.exception;

import org.evm.lib.ErrorCode;
import org.evm.lib.base.dto.BaseResponse;
import org.evm.lib.base.exception.BaseException;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AuthenticationException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public BaseResponse<?> handleAuthenticationException(AuthenticationException ex) {
        log.warn("[Security] Authentication failed: {}", ex.getMessage());
        return BaseResponse.failure(ErrorCode.UNAUTHORIZED);
    }

    @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public BaseResponse<?> handleAccessDeniedException(AccessDeniedException ex) {
        log.warn("[Security] Access denied: {}", ex.getMessage());
        return BaseResponse.failure(ErrorCode.ACCESS_DENIED);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public BaseResponse<?> handleEntityNotFound(EntityNotFoundException ex) {
        log.warn("[Entity] Not found: {}", ex.getMessage());
        return BaseResponse.failure(ErrorCode.ENTITY_NOT_FOUND);
    }

    @ExceptionHandler(BaseException.class)
    public BaseResponse<?> handleBaseException(BaseException ex) {
        log.error("[Application] BaseException: {}", ex.getMessage());
        return BaseResponse.failure(ex.getErrorCode());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public BaseResponse<?> handleValidationError(MethodArgumentNotValidException ex) {
        log.warn("[Validation] Validation failed: {}", ex.getMessage());
        return BaseResponse.failure(ErrorCode.VALIDATION_FAILED);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public BaseResponse<?> handleConstraintViolation(ConstraintViolationException ex) {
        log.warn("[Validation] Constraint violation: {}", ex.getMessage());
        return BaseResponse.failure(ErrorCode.CONSTRAINT_VIOLATION);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public BaseResponse<?> handleGenericException(Exception ex) {
        log.error("[System] Unexpected error: {}", ex.getMessage(), ex);
        return BaseResponse.failure(ErrorCode.INTERNAL_SERVER_ERROR);
    }
}
