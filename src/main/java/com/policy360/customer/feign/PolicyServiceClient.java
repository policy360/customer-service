package com.policy360.customer.feign;


import com.policy360.customer.entity.Policy;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "policy-service", url = "http://localhost:8082") // 8082 is policy-service port
public interface PolicyServiceClient {

    @PostMapping("/api/policies")
    Policy createPolicy(@RequestBody Policy policy);

    @GetMapping("/api/policies")
    List<Policy> getAllPolicies();

    @GetMapping("/api/policies/customer/{customerId}")
    List<Policy> getPoliciesByCustomerId(@PathVariable Long customerId);
}
