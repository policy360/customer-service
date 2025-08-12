package com.policy360.customer.service;


import com.policy360.customer.dto.CustomerDto;
import com.policy360.customer.entity.Customer;
import com.policy360.customer.entity.Policy;
import com.policy360.customer.feign.PolicyServiceClient;
import com.policy360.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repository;
    private final PolicyServiceClient policyServiceClient;

    public Customer createCustomer(CustomerDto dto) {
        Customer customer = Customer.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .address(dto.getAddress())
                .city(dto.getCity())
                .state(dto.getState())
                .zipCode(dto.getZipCode())
                .kycIdType(dto.getKycIdType())
                .kycIdNumber(dto.getKycIdNumber())
                .kycVerifiedDate(dto.getKycVerifiedDate())
                .build();
        // save the cutomer to repository then only the customerId gets generated
        Customer savedCustomer = repository.save(customer);

        // policy payload
        Policy policy = new Policy();
        policy.setPolicyNumber("POL-" + System.currentTimeMillis());
        policy.setPolicyType("LIFE");
        policy.setPremiumAmount(5000.0);
        policy.setStartDate(LocalDate.now());
        policy.setEndDate(LocalDate.now().plusYears(1));
        policy.setStatus("ACTIVE");
        policy.setCustomerId(customer.getId());

        // create new policy
        Policy createdPolicy = policyServiceClient.createPolicy(policy);

        //assign policyId to respective customer
        savedCustomer.setPolicyId(createdPolicy.getId());

        return repository.save(savedCustomer);
    }

    public Customer updateCustomer(Long id, CustomerDto dto) {
        return repository.findById(id).map(existing -> {
            existing.setFirstName(dto.getFirstName());
            existing.setLastName(dto.getLastName());
            existing.setEmail(dto.getEmail());
            existing.setPhone(dto.getPhone());
            existing.setAddress(dto.getAddress());
            existing.setCity(dto.getCity());
            existing.setState(dto.getState());
            existing.setZipCode(dto.getZipCode());
            existing.setKycIdType(dto.getKycIdType());
            existing.setKycIdNumber(dto.getKycIdNumber());
            existing.setKycVerifiedDate(dto.getKycVerifiedDate());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Customer getCustomerById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public void deleteCustomer(Long id) {
        repository.deleteById(id);
    }
}
