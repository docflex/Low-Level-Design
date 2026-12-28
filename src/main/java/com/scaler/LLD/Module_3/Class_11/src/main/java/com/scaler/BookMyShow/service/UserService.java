package com.scaler.BookMyShow.service;

import com.scaler.BookMyShow.model.User;
import com.scaler.BookMyShow.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;   // bean from SecurityConfig

    public User signUp(String email, String password) {
        // Validate Email already Exists
        boolean userExists = userRepository.findByEmail(email).isPresent();

        if (userExists) {
            throw new RuntimeException("Cannot Sign Up as User Already Exists");
        }

        User user = User.builder()
                .email(email)
                .password(passwordEncoder.encode(password))
                .build();

        return userRepository.save(user);
    }

    /**
     * matches() reads the salt and cost out of the stored hash and hashes
     * the attempt the same way. Never encode() and compare: every encode()
     * picks a new random salt. One message for both failures, so a caller
     * can't probe which emails have accounts.
     */
    public User login(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException(
                        "Invalid email or password"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }
        return user;
    }
}
