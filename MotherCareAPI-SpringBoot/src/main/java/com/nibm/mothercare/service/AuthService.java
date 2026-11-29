package com.nibm.mothercare.service;

import com.nibm.mothercare.dto.LoginRequest;
import com.nibm.mothercare.dto.LoginResponse;
import com.nibm.mothercare.dto.UserDto;
import com.nibm.mothercare.entity.User;
import com.nibm.mothercare.entity.PregnantMother;
import com.nibm.mothercare.repository.UserRepository;
import com.nibm.mothercare.repository.PregnantMotherRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PregnantMotherRepository pregnantMotherRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            UserRepository userRepository,
            PregnantMotherRepository pregnantMotherRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.pregnantMotherRepository = pregnantMotherRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public LoginResponse login(LoginRequest request) {

        // Validate input
        if (request.getEmail() == null ||
                request.getEmail().trim().isEmpty() ||
                request.getPassword() == null ||
                request.getPassword().isEmpty()) {

            return new LoginResponse(
                    false,
                    "Email and password are required"
            );
        }

        // Find user by email
        Optional<User> optionalUser =
                userRepository.findByEmail(request.getEmail().trim());

        if (optionalUser.isEmpty()) {

            return new LoginResponse(
                    false,
                    "Invalid email or password"
            );
        }

        User user = optionalUser.get();

        String storedPassword = user.getPassword();

        boolean passwordValid = false;

        // BCrypt password verification
        if (storedPassword != null &&
                storedPassword.startsWith("$2")) {

            passwordValid = passwordEncoder.matches(
                    request.getPassword(),
                    storedPassword
            );
        }

        // Plain text password verification (legacy passwords)
        if (!passwordValid &&
                storedPassword != null &&
                storedPassword.equals(request.getPassword())) {

            passwordValid = true;
        }

        if (!passwordValid) {

            return new LoginResponse(
                    false,
                    "Invalid email or password"
            );
        }

        // Create User DTO
        UserDto userDto = new UserDto(
                user.getUserId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getAddress(),
                user.getDateOfBirth(),
                user.getRole(),
                user.getCreatedAt()
        );

        // Get actual Mother ID
        Integer motherId = null;

        if (user.getRole() != null &&
                (user.getRole().equalsIgnoreCase("MOTHER") ||
                        user.getRole().equalsIgnoreCase("PREGNANT_MOTHER"))) {

            Optional<PregnantMother> optionalMother =
                    pregnantMotherRepository.findByUser_UserId(
                            user.getUserId()
                    );

            if (optionalMother.isEmpty()) {

                return new LoginResponse(
                        false,
                        "Pregnant mother profile not found for this user"
                );
            }

            motherId = optionalMother.get().getMotherId();
        }

        // Return login response with actual Mother ID
        return new LoginResponse(
                true,
                "Login successful",
                userDto,
                motherId
        );
    }
}