package com.example.wordleapi.service;

import com.example.wordleapi.dto.LoginResponseDto;
import com.example.wordleapi.dto.TokenDto;
import com.example.wordleapi.entity.Role;
import com.example.wordleapi.entity.RoleEnum;
import com.example.wordleapi.entity.User;
import com.example.wordleapi.repository.RoleRepository;
import com.example.wordleapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authManager;
    private final JwtServiceImpl jwtService;
    private final UserDetailsService userDetailsService;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    @Override
    public LoginResponseDto login(String username, String password) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );
        UserDetails user = userDetailsService.loadUserByUsername(username);
        String accessToken = jwtService.generateToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);
        System.out.println("my sadness is already happening "+user.getAuthorities());

        return new LoginResponseDto(accessToken, refreshToken);
    }

    @Override
    public String register(String username, String password) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new IllegalArgumentException("Username is already in use");
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        Role role = roleRepository.findByName(RoleEnum.ROLE_USER)
                        .orElseThrow(() -> new IllegalArgumentException("Role is not found"));
        user.setRole(role);
        userRepository.save(user);
        return "User created";
    }

    @Override
    public TokenDto refreshToken(String refreshToken) {
        String username = jwtService.extractUsername(refreshToken);
        UserDetails user = userDetailsService.loadUserByUsername(username);

        if(!jwtService.isTokenValid(refreshToken, user)) {
            throw new RuntimeException("Invalid refresh token");
        }
        String accessToken = jwtService.generateToken(user);
        return new TokenDto(accessToken);
    }


}
