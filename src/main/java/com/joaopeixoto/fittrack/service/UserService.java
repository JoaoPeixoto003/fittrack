package com.joaopeixoto.fittrack.service;

import com.joaopeixoto.fittrack.dto.LoginRequest;
import com.joaopeixoto.fittrack.dto.LoginResponse;
import com.joaopeixoto.fittrack.dto.RegisterRequest;
import com.joaopeixoto.fittrack.entity.User;
import com.joaopeixoto.fittrack.repository.UserRepository;
import com.joaopeixoto.fittrack.security.JwtService;
import com.joaopeixoto.fittrack.security.Role;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserService(
            UserRepository userRepository,
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public void register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email já registado.");
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(Role.USER);

        userRepository.save(user);
    }

    public LoginResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()));

        String token = jwtService.generateToken(request.getEmail());

        return new LoginResponse(token);
    }
}