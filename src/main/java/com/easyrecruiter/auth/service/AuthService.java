package com.easyrecruiter.auth.service;

import com.easyrecruiter.auth.dto.AuthRequest;
import com.easyrecruiter.auth.dto.AuthResponse;
import com.easyrecruiter.auth.dto.RegisterRequest;

public interface AuthService {

    /**
     * Registers a new user with the provided registration request.
     *
     * @param registerRequest the registration request containing user details
     * @return a response containing the authentication token
     */
    AuthResponse register(RegisterRequest registerRequest);

    /**
     * Authenticates a user with the provided authentication request.
     *
     * @param authRequest the authentication request containing user credentials
     * @return a response containing the authentication token
     */
    AuthResponse login(AuthRequest authRequest);
}
