package com.nibm.mothercare.service;

import com.nibm.mothercare.entity.User;
import com.nibm.mothercare.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.nibm.mothercare.entity.Pregnancy;
import com.nibm.mothercare.dto.PregnantMotherDTO;
import com.nibm.mothercare.repository.PregnancyRepository;
import java.util.ArrayList;
import java.util.List;


import java.util.Optional;

/**
 * Service for general user operations shared across all roles.
 * Handles profile update, password change.
 */
@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final PregnancyRepository pregnancyRepository;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       PregnancyRepository pregnancyRepository) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.pregnancyRepository = pregnancyRepository;
    }

    public Optional<User> getUserById(int userId) {
        return userRepository.findById(userId);
    }

    public User updateUser(int userId, String name, String phone, String address, String dateOfBirth) {
        User u = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));
        if (name != null && !name.isBlank()) u.setName(name);
        if (phone != null && !phone.isBlank()) u.setPhone(phone);
        if (address != null && !address.isBlank()) u.setAddress(address);
        if (dateOfBirth != null && !dateOfBirth.isBlank()) u.setDateOfBirth(dateOfBirth);
        return userRepository.save(u);
    }

    /**
     * Change user password.
     * Supports both BCrypt-hashed passwords and legacy plain-text passwords.
     *
     * @return true if password was changed, false if currentPassword is incorrect
     */
    public boolean changePassword(int userId, String currentPassword, String newPassword) {
        User u = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));

        String stored = u.getPassword();
        boolean valid = false;

        // Check BCrypt
        if (stored != null && stored.startsWith("$2")) {
            valid = passwordEncoder.matches(currentPassword, stored);
        }
        // Fallback: plain-text (legacy / demo accounts)
        if (!valid && stored != null && stored.equals(currentPassword)) {
            valid = true;
        }

        if (!valid) {
            return false;
        }

        u.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(u);
        return true;
    }

    public List<PregnantMotherDTO> getPregnantMothers() {

        List<User> mothers = userRepository.findByRoleIgnoreCase("MOTHER");

        List<PregnantMotherDTO> result = new ArrayList<>();

        for (User mother : mothers) {

            Pregnancy pregnancy = pregnancyRepository
                    .findFirstByMotherIdOrderByPregnancyIdDesc(mother.getUserId())
                    .orElse(null);

            if (pregnancy != null) {
                result.add(new PregnantMotherDTO(
                        mother.getUserId(),
                        pregnancy.getPregnancyId(),
                        mother.getName(),
                        pregnancy.getCurrentWeek(),
                        pregnancy.getStatus()
                ));
            }
        }

        return result;
    }
}
