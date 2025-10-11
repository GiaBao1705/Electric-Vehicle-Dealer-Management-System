package org.evm.lib.api;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@Schema(description = "Standard API Response Wrapper")
public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;
}

