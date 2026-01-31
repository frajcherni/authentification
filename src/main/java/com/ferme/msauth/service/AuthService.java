package com.ferme.msauth.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ferme.msauth.dto.ApiResponse;
import com.ferme.msauth.dto.UserResponse;
import com.ferme.msauth.entity.User;
import com.ferme.msauth.repository.UserRepository;
import com.ferme.msauth.security.JwtUtil;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    // login
    public ApiResponse<UserResponse> login(String username, String password) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        if (!user.isEnabled()) {
            throw new RuntimeException("Account is not enabled");
        }

        String token = jwtUtil.generateToken(username, user.getId());

        UserResponse userRes = new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getRole(),
                token);

        return new ApiResponse<>(1, userRes);
    }

    // register
    public ApiResponse<UserResponse> register(String username, String password) {

        if (userRepository.findByUsername(username).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("USER");
        userRepository.save(user);

        String token = jwtUtil.generateToken(username, user.getId());

        UserResponse userRes = new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getRole(),
                token);

        return new ApiResponse<>(1, userRes);
    }

}