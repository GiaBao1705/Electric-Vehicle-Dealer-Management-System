package org.evm.lib.base.exception;

import lombok.Getter;
import org.evm.lib.api.ApiResponse;

@Getter
public class BaseException extends RuntimeException {
    protected ApiResponse<String> errors;

    public BaseException(String message) {
        super(message);
    }

    public BaseException(String message, Throwable cause) {
        super(message, cause);
    }
}
