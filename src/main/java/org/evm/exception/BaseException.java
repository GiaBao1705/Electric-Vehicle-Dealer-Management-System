package org.evm.exception;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;

@Getter
@Slf4j
public abstract class BaseException extends RuntimeException {
    // Hold a ResponseEntity<?> so handlers can return it directly (generic
    // ApiResponse<T>)
    protected ResponseEntity<?> response;

    public BaseException(String message) {
        super(message);
        log.error(message);
    }

    public BaseException(String message, Throwable cause) {
        super(message, cause);
        log.error(message);
    }
}
