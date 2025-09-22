package org.evm.exception;

import org.evm.lib.ErrorCode;
import org.evm.lib.base.dto.BaseResponse;
import org.evm.lib.base.exception.BaseException;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public BaseResponse<?> handleEntityNotFound(EntityNotFoundException ex) {
        return BaseResponse.failure(ErrorCode.ENTITY_NOT_FOUND);
    }

    @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public BaseResponse<?> handleAccessDeniedException(AccessDeniedException ex) {
        return BaseResponse.failure(ErrorCode.ACCESS_DENIED);
    }

    @ExceptionHandler(BaseException.class)
    @ResponseStatus
    public BaseResponse<?> handleBaseException(BaseException ex) {
        ex.printStackTrace();
        return BaseResponse.failure(ex.getErrorCode());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public BaseResponse<?> handleValidationError(MethodArgumentNotValidException ex) {
        return BaseResponse.failure(ErrorCode.VALIDATION_FAILED);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public BaseResponse<?> handleConstraintViolation(ConstraintViolationException ex) {
        return BaseResponse.failure(ErrorCode.CONSTRAINT_VIOLATION);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public BaseResponse<?> handleGenericException(Exception ex) {
        return BaseResponse.failure(ErrorCode.INTERNAL_SERVER_ERROR);
    }
}
