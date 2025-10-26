package org.evm.mapper;

import org.evm.domain.dto.response.CustomerResponse;
import org.evm.domain.entity.Customer;

public class CustomerMapper {

    public static CustomerResponse mapToCustomerResponse(Customer customer) {
        return CustomerResponse.builder()
                .id(customer.getId())
                .fullName(customer.getFullName())
                .email(customer.getEmail())
                .phone(customer.getPhone())
                .address(customer.getAddress())
                .dob(customer.getDob())
                .customerType(customer.getCustomerType())
                .createdAt(customer.getCreatedAt())
                .lastModifiedAt(customer.getLastModifiedAt())
                .build();
    }
}
