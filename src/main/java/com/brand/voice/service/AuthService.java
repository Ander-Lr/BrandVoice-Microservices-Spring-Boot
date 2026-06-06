package com.brand.voice.service;

import com.brand.voice.dto.AuthResponse;
import com.brand.voice.dto.LoginRequest;
import com.brand.voice.dto.RegisterRequest;
import com.brand.voice.entity.*;
import com.brand.voice.repository.*;
import com.brand.voice.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZonedDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final EmpresaRepository empresaRepository;
    private final RoleRepository roleRepository;
    private final LogRepository logRepository;
    private final TokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        // 1. Get or Create 'USUARIO' Role
        Role role = roleRepository.findByName("USUARIO")
                .orElseGet(() -> roleRepository.save(Role.builder().name("USUARIO").build()));

        // 2. Create User
        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .isActive(true)
                .build();
        userRepository.save(user);

        // 4. Create Registration Log
        Log log = Log.builder()
                .action("REGISTRO")
                .user(user)
                .build();
        logRepository.save(log);

        // 5. Generate Token
        String jwt = jwtService.generateToken(user);
        saveUserToken(user, jwt);

        return AuthResponse.builder()
                .token(jwt)
                .build();
    }

    @Transactional
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow();
        
        user.setLastLogin(ZonedDateTime.now());
        userRepository.save(user);

        Log log = Log.builder()
                .action("INICIO_SESION")
                .user(user)
                .build();
        logRepository.save(log);

        String jwt = jwtService.generateToken(user);
        saveUserToken(user, jwt);

        return AuthResponse.builder()
                .token(jwt)
                .build();
    }

    @Transactional
    public void logout(String jwtToken) {
        Optional<Token> storedToken = tokenRepository.findByToken(jwtToken);
        if (storedToken.isPresent()) {
            Token token = storedToken.get();
            token.setRevoked(true);
            token.setRevokedAt(ZonedDateTime.now());
            tokenRepository.save(token);
        }
    }

    private void saveUserToken(User user, String jwt) {
        Token token = Token.builder()
                .user(user)
                .token(jwt)
                .expiresAt(ZonedDateTime.now().plusDays(1)) // Synchronize with jwtService expiration
                .revoked(false)
                .build();
        tokenRepository.save(token);
    }
}
