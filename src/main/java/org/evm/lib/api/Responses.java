package org.evm.lib.api;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

public final class Responses {
    private Responses() {}

    // OK + data
    public static <T> ResponseEntity<ApiResponse<T>> ok(T data, String message ) {
        return Responses.<T>with(HttpStatus.OK)
//                .code("OK")
                .message(message)
                .success(true)
                .body(data);
    }

    // 204, vẫn cho phép chain thêm message/path nếu thích
    public static Builder<Void> noContent(String message) {
        return Responses.<Void>with(HttpStatus.NO_CONTENT).message(message);
//                .code("NO_CONTENT");
    }

    // 201 + Location header
    public static Builder<Void> created(String location) {
        return Responses.<Void>with(HttpStatus.CREATED)
//                .code("CREATED")
                .header(HttpHeaders.LOCATION, location);
    }

    // 400 + message lỗi
    public static Builder<Void> badRequest(String message) {
        return Responses.<Void>with(HttpStatus.BAD_REQUEST)
//                .code("BAD_REQUEST")
                .success(false)
                .message(message);
    }

    /* ---------- Builder gốc (giống ResponseEntity.status().body()) ---------- */

    // !!! Generic method
    public static <T> Builder<T> with(HttpStatus status) {
        return new Builder<>(status);
    }

    public static class Builder<T> {
        private final HttpStatus httpStatus;
        private final HttpHeaders headers = new HttpHeaders();
//        private String code;
        private String message;
        private Map<String, Object> errors;
        private boolean success;

        private Builder(HttpStatus status) { this.httpStatus = status; }

//        public Builder<T> code(String code) { this.code = code; return this; }
        public Builder<T> message(String message) { this.message = message; return this; }
        public Builder<T> errors(Map<String, Object> errors) { this.errors = errors; return this; }
        public Builder<T> header(String name, String value) { this.headers.add(name, value); return this; }
        public Builder<T> success(boolean success) { this.success = success; return this; }
        public ResponseEntity<ApiResponse<T>> body(T data) {
            ApiResponse<T> payload = ApiResponse.<T>builder()
                    .message(message != null ? message : httpStatus.getReasonPhrase())
                    .errors(errors)
                    .success(success)
                    .data(data)
                    .build();

            return new ResponseEntity<>(payload, headers, httpStatus);
        }

        // Không ép sang Void nữa — để T giữ nguyên,
        // và cho phép gọi ở các case như 204/400 với T = Void
        public ResponseEntity<ApiResponse<T>> build() {
            return body(null);
        }


    }
}
