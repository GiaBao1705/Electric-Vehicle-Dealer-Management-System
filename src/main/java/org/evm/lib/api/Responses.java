package org.evm.lib.api;

import java.net.URI;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public final class Responses {
    private Responses() {
    }

    // OK + data
    public static <T> ResponseEntity<ApiResponse<T>> ok(T data, String message) {
        return Responses.<T>withStatus(HttpStatus.OK)
                .message(message)
                .body(data);
    }

    // 204
    public static ResponseEntity<ApiResponse<Void>> noContent(String message) {
        return Responses.<Void>withStatus(HttpStatus.NO_CONTENT)
                .message(message)
                .build();
    }

    public static ResponseEntity<ApiResponse<Void>> noContent() {
        return Responses.<Void>withStatus(HttpStatus.NO_CONTENT).build();
    }

    // 201 + Location header
    public static Builder<Void> created(String location) {
        return created(URI.create(location));
    }

    public static Builder<Void> created(URI location) {
        return Responses.<Void>withStatus(HttpStatus.CREATED)
                .header(HttpHeaders.LOCATION, location != null ? location.toString() : null);
    }

    // 400 + error message
    public static Builder<Void> badRequest(String message) {
        return Responses.<Void>withStatus(HttpStatus.BAD_REQUEST)
                .message(message);
    }

    public static Builder<Void> badRequest() {
        return Responses.<Void>withStatus(HttpStatus.BAD_REQUEST);
    }

    // Base builder (similar to ResponseEntity.status(...).body(...))
    public static <T> Builder<T> withStatus(HttpStatus status) {
        return new Builder<>(status);
    }

    public static class Builder<T> {
        private final HttpStatus httpStatus;
        private final HttpHeaders headers = new HttpHeaders();
        private String message;
        private Boolean success; // null => infer from status

        private Builder(HttpStatus status) {
            this.httpStatus = status;
        }

        public Builder<T> message(String message) {
            this.message = message;
            return this;
        }

        public Builder<T> header(String name, String value) {
            if (name != null && value != null) {
                this.headers.add(name, value);
            }
            return this;
        }

        public Builder<T> headers(HttpHeaders headers) {
            if (headers != null) {
                this.headers.addAll(headers);
            }
            return this;
        }

        public Builder<T> success(boolean success) {
            this.success = success;
            return this;
        }

        public ResponseEntity<ApiResponse<T>> body(T data) {
            boolean resolvedSuccess = (success != null) ? success : httpStatus.is2xxSuccessful();

            ApiResponse<T> payload = ApiResponse.<T>builder()
                    .message(message != null ? message : httpStatus.getReasonPhrase())
                    .success(resolvedSuccess)
                    .data(data)
                    .build();

            return new ResponseEntity<>(payload, headers, httpStatus);
        }

        // Allows 204/400 with T kept as-is (e.g., T = Void)
        public ResponseEntity<ApiResponse<T>> build() {
            return body(null);
        }
    }
}