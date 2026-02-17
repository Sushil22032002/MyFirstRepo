package com.auth.service;

import com.auth.dto.RegistrationRequestDTO;
import com.auth.dto.UserResponseDTO;
import com.auth.entity.User;
import com.auth.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public UserResponseDTO registerUser(RegistrationRequestDTO request) {

        // Check if user already exists with email or mobile number
        Optional<User> existingUserByEmail = userRepository.findByEmail(request.getEmail());
        Optional<User> existingUserByMobile = userRepository.findByMobileNumber(request.getMobileNumber());

        if (existingUserByEmail.isPresent()) {
            throw new IllegalArgumentException("Email already exists");
        }
        if (existingUserByMobile.isPresent()) {
            throw new IllegalArgumentException("Mobile number already exists");
        }

        // Create new user
        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .mobileNumber(request.getMobileNumber())
                .password(request.getPassword())  // Should be encrypted
                .build();

        userRepository.save(user);

        // Return the user response DTO
        UserResponseDTO response = new UserResponseDTO();
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setMobileNumber(user.getMobileNumber());

        return response;
    }

    public String generateOTP(String emailOrMobile) {
        // Generate OTP
        Random random = new Random();
        int otp = 1000 + random.nextInt(9000);  // Generate OTP between 1000 and 9999

        Optional<User> userByEmail = userRepository.findByEmail(emailOrMobile);
        Optional<User> userByMobile = userRepository.findByMobileNumber(emailOrMobile);

        User user;
        if (userByEmail.isPresent()) {
            user = userByEmail.get();
        } else if (userByMobile.isPresent()) {
            user = userByMobile.get();
        } else {
            throw new IllegalArgumentException("User not found");
        }

        user.setOtp(Long.valueOf(otp));
        userRepository.save(user);

        return String.valueOf(otp);
    }

    public String verifyOTP(String emailOrMobile, Long otp) {
        Optional<User> userByEmail = userRepository.findByEmail(emailOrMobile);
        Optional<User> userByMobile = userRepository.findByMobileNumber(emailOrMobile);

        User user;
        if (userByEmail.isPresent()) {
            user = userByEmail.get();
        } else if (userByMobile.isPresent()) {
            user = userByMobile.get();
        } else {
            return "User not found";  // Return message if user is not found
        }

        if (user.getOtp().equals(otp)) {
            return "Verified";  // Return success message if OTP is correct
        } else {
            return "Wrong OTP";  // Return error message if OTP is incorrect
        }
    }
}
