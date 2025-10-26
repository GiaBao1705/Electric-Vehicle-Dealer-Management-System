package org.evm.service.implement;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.evm.domain.dto.request.CreateCustomerRequest;
import org.evm.domain.dto.request.UpdateCustomerRequest;
import org.evm.domain.dto.response.CustomerResponse;
import org.evm.domain.entity.Customer;
import org.evm.mapper.CustomerMapper;
import org.evm.repository.CustomerRepository;
import org.evm.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public CustomerResponse createCustomer(CreateCustomerRequest request) {
        var customer = Customer.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .address(request.getAddress())
                .dob(request.getDob())
                .customerType(request.getCustomerType())
                .build();

        var savedCustomer = customerRepository.save(customer);
        return CustomerMapper.mapToCustomerResponse(savedCustomer);
    }

    @Override
    public List<CustomerResponse> getAllCustomers() {
        return customerRepository.findAll().stream()
                .map(CustomerMapper::mapToCustomerResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CustomerResponse getCustomerById(UUID id) {
        var customer = customerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Customer not found with id: " + id));
        return CustomerMapper.mapToCustomerResponse(customer);
    }

    @Override
    public CustomerResponse updateCustomer(UUID id, UpdateCustomerRequest request) {
        var customer = customerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Customer not found with id: " + id));

        // Update fields if provided
        if (request.getFullName() != null) {
            customer.setFullName(request.getFullName());
        }
        if (request.getEmail() != null) {
            customer.setEmail(request.getEmail());
        }
        if (request.getPhone() != null) {
            customer.setPhone(request.getPhone());
        }
        if (request.getAddress() != null) {
            customer.setAddress(request.getAddress());
        }
        if (request.getDob() != null) {
            customer.setDob(request.getDob());
        }
        if (request.getCustomerType() != null) {
            customer.setCustomerType(request.getCustomerType());
        }

        var updatedCustomer = customerRepository.save(customer);
        return CustomerMapper.mapToCustomerResponse(updatedCustomer);
    }

    @Override
    public void deleteCustomer(UUID id) {
        var customer = customerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Customer not found with id: " + id));
        customerRepository.delete(customer);
    }
}
