package org.evm.exception;

import org.evm.lib.api.Responses;
import org.springframework.http.HttpStatus;

public class AuthException extends BaseException {
    public AuthException(String message) {
        super(message);
        this.response = Responses.withStatus(HttpStatus.UNAUTHORIZED)
                .message(message)
                .success(false)
                .build();
    }

    public AuthException(String message, Throwable cause) {
        super(message, cause);
        this.response = Responses.withStatus(HttpStatus.UNAUTHORIZED)
                .message(message)
                .success(false)
                .build();
    }
}
