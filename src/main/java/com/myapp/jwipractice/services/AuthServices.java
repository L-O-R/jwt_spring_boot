package com.myapp.jwipractice.services;

import com.myapp.jwipractice.dto.AuthResponseDTO;
import com.myapp.jwipractice.dto.LoginRequestDTO;
import com.myapp.jwipractice.dto.RegisterRequestDTO;
import com.myapp.jwipractice.model.Role;
import com.myapp.jwipractice.model.User;
import com.myapp.jwipractice.repository.UserRepository;
import com.myapp.jwipractice.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServices {

    private final UserRepository      userRepository;
    private final PasswordEncoder     passwordEncoder;
    private final JwtService          jwtService;
    private final AuthenticationManager authManager;

    public AuthServices(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService,
                       AuthenticationManager authManager) {
        this.userRepository  = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService      = jwtService;
        this.authManager     = authManager;
    }

    public AuthResponseDTO register(RegisterRequestDTO request) { // Line 32

        if (userRepository.existsByEmail(request.getEmail())) {   // Line 34
            throw new RuntimeException(
                    "Email already registered: " + request.getEmail());
        }

        User user = new User(                                     // Line 39
                request.getName(),
                request.getEmail(),
                passwordEncoder.encode(request.getPassword()),    // Line 42
                Role.USER                                         // Line 43
        );

        userRepository.save(user);                                // Line 46

        String token = jwtService.generateToken(user);            // Line 48
        return new AuthResponseDTO(token);                        // Line 49
    }

    public AuthResponseDTO login(LoginRequestDTO request) {       // Line 52

        authManager.authenticate(                                 // Line 54
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByEmail(request.getEmail()) // Line 61
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtService.generateToken(user);            // Line 64
        return new AuthResponseDTO(token);                        // Line 65
    }
}