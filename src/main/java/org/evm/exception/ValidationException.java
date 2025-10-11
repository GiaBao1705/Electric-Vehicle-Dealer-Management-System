package org.evm.exception;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public class ValidationException extends BaseException {
    private final Map<String, String> errors;

    public ValidationException(String message) {
        super(message);
        this.errors = new HashMap<>();
    }

    public ValidationException(String message, Map<String, String> errors) {
        super(message);
        this.errors = errors != null ? errors : new HashMap<>();
    }

    public ValidationException(String field, String errorMessage) {
        super("Validation failed");
        this.errors = new HashMap<>();
        this.errors.put(field, errorMessage);
    }

    public void addError(String field, String errorMessage) {
        this.errors.put(field, errorMessage);
    }

    public boolean hasErrors() {
        return !errors.isEmpty();
    }
}

