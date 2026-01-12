package com.cookconnect.service;

import com.cookconnect.dto.AuthDto;
import com.cookconnect.model.Customer;
import com.cookconnect.model.UserRole;
import com.cookconnect.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AuthService {

    @Autowired
    private CustomerRepository customerRepository;

    private final Map<String, String> otpStore = new ConcurrentHashMap<>();

    public String sendOtp(String phoneNumber) {
        String otp = String.format("%06d", new Random().nextInt(999999));
        otpStore.put(phoneNumber, otp);

        System.out.println("DEBUG: OTP for " + phoneNumber + " is: " + otp);

        return "OTP sent successfully";
    }

    public Optional<AuthDto.AuthResponse> verifyOtp(String phoneNumber, String otp) {
        String storedOtp = otpStore.get(phoneNumber);

        if (storedOtp != null && storedOtp.equals(otp)) {
            otpStore.remove(phoneNumber);

            Customer customer = customerRepository.findByPhoneNumber(phoneNumber)
                    .orElseGet(() -> createNewCustomer(phoneNumber));

            return Optional.of(new AuthDto.AuthResponse(
                    customer.getId(),
                    customer.getPhoneNumber(),
                    customer.getName(),
                    customer.getRole(),
                    "mock-jwt-token-" + customer.getId()));
        }

        return Optional.empty();
    }

    private Customer createNewCustomer(String phoneNumber) {
        Customer customer = new Customer();
        customer.setPhoneNumber(phoneNumber);
        customer.setName("New Customer");
        customer.setRole(UserRole.CUSTOMER);
        return customerRepository.save(customer);
    }
}
