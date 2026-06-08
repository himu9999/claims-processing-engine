package com.claimsengine.authservice.service;

import com.claimsengine.authservice.dto.AuthResponseDTO;
import com.claimsengine.authservice.dto.LoginRequestDTO;
import com.claimsengine.authservice.dto.RegisterRequestDTO;
import com.claimsengine.authservice.model.User;
import com.claimsengine.authservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public User registerUser(RegisterRequestDTO request) {
        // 1. Verify username is unique
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists in the system.");
        }

        // 2. Map DTO to the Database Entity
        User newUser = new User();
        newUser.setUsername(request.getUsername());
        newUser.setEmail(request.getEmail());

        // 3. Hash the password
        newUser.setPassword(passwordEncoder.encode(request.getPassword()));

        // 4. Set default system role
        newUser.setRole("ROLE_USER");

        // 5. Save to PostgreSQL
        return userRepository.save(newUser);
    }

    public AuthResponseDTO login(LoginRequestDTO request) {
        // 1. Find the user in the PostgreSQL database
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Check if the provided password matches the hashed password in the database
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        // 3. Passwords match! Generate the passport (JWT)
        String token = jwtService.generateToken(user.getUsername(), user.getRole());

        // 4. Return the token to the user
        return new AuthResponseDTO(token, user.getUsername());
    }
}