package org.evm.service;

import org.evm.domain.dto.request.CreateCustomerRequest;
import org.evm.domain.dto.request.UpdateCustomerRequest;
import org.evm.domain.dto.response.CustomerResponse;

import java.util.List;
import java.util.UUID;

public interface CustomerService {
    CustomerResponse createCustomer(CreateCustomerRequest request);

    List<CustomerResponse> getAllCustomers();

    CustomerResponse getCustomerById(UUID id);

    CustomerResponse updateCustomer(UUID id, UpdateCustomerRequest request);

    void deleteCustomer(UUID id);
}
