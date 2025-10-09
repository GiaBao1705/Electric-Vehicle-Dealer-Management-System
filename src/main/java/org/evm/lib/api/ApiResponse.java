package org.evm.lib.api;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.Map;

@Getter
@Setter
@Builder
@Schema(description = "Standard API Response Wrapper")
public class ApiResponse<T> {

    @Schema(description = "kết quả của service true/false", example = "true")
    private boolean success;

    @Schema(description = "Thông điệp cho client/developer", example = "Success")
    private String message;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @Schema(description = "Dữ liệu kết quả (generic)")
    private T data;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @Schema(description = "Thông tin lỗi dạng key-value", example = "{\"field\":\"email\",\"reason\":\"invalid\"}")
    private Map<String, Object> errors;
}