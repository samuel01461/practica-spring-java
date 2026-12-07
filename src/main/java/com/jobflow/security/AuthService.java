
package com.jobflow.security;

import com.jobflow.user.UserService;
import com.jobflow.user.dto.CreateUserRequest;
import com.jobflow.security.dto.*;

import org.springframework.stereotype.Service;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService userDetailsService;
    private final JwtService jwtService;
    private final UserService userService;

    public AuthService(
            AuthenticationManager authenticationManager,
            CustomUserDetailsService userDetailsService,
            JwtService jwtService,
            UserService userService
    ) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
        this.userService = userService;
    }

    public AuthResponse register(CreateUserRequest request) {
        userService.create(request);

        UserPrincipal user = (UserPrincipal)
                userDetailsService.loadUserByUsername(request.email());

        return new AuthResponse(
                jwtService.generateToken(user),
                "Bearer"
        );
    }

    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
                )
        );

        UserPrincipal user = (UserPrincipal)
                userDetailsService.loadUserByUsername(request.email());

        return new AuthResponse(
                jwtService.generateToken(user),
                "Bearer"
        );
    }
}
