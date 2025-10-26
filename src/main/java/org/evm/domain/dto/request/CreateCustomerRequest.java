package org.evm.domain.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.evm.domain.constant.CustomerType;

import java.time.LocalDateTime;

@Data
public class CreateCustomerRequest {
    @NotBlank(message = "Full name is required")
    private String fullName;

    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone is required")
    private String phone;

    private String address;

    private LocalDateTime dob;

    @NotNull(message = "Customer type is required")
    private CustomerType customerType;
}
