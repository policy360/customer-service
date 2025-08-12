package com.policy360.customer.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "First name is mandatory")
    @Size(max = 50, message = "First name must not exceed 50 characters")
    private String firstName;

    @NotBlank(message = "Last name is mandatory")
    @Size(max = 50, message = "Last name must not exceed 50 characters")
    private String lastName;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Invalid email format")
    @Size(max = 100, message = "Email must not exceed 100 characters")
    private String email;

    @NotBlank(message = "Phone number is mandatory")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid Indian phone number format")
    private String phone;

    @NotBlank(message = "Address is mandatory")
    @Size(max = 255, message = "Address must not exceed 255 characters")
    private String address;

    @NotBlank(message = "City is mandatory")
    @Size(max = 50, message = "City must not exceed 50 characters")
    private String city;

    @NotBlank(message = "State is mandatory")
    @Size(max = 50, message = "State must not exceed 50 characters")
    private String state;

    @NotBlank(message = "Zip code is mandatory")
    @Pattern(regexp = "^[1-9][0-9]{5}$", message = "Invalid Indian ZIP code format")
    private String zipCode;

    @NotBlank(message = "KYC ID type is mandatory")
    @Size(max = 30, message = "KYC ID type must not exceed 30 characters")
    private String kycIdType;  // e.g., Aadhar, Passport

    @NotBlank(message = "KYC ID number is mandatory")
    @Size(max = 50, message = "KYC ID number must not exceed 50 characters")
    private String kycIdNumber;

    private LocalDate kycVerifiedDate;

    private Long policyId; // Link to policy-service
}

