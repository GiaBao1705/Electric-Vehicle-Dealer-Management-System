package org.evm.domain.dto.request;

import jakarta.validation.constraints.Email;
import lombok.Data;
import org.evm.domain.constant.CustomerType;

import java.time.LocalDateTime;

@Data
public class UpdateCustomerRequest {
    private String fullName;

    @Email(message = "Invalid email format")
    private String email;

    private String phone;

    private String address;

    private LocalDateTime dob;

    private CustomerType customerType;
}
