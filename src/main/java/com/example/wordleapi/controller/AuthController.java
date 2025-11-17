package com.example.wordleapi.controller;

import com.example.wordleapi.dto.LoginRequestDto;
import com.example.wordleapi.dto.LoginResponseDto;
import com.example.wordleapi.dto.TokenDto;
import com.example.wordleapi.service.AuthServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthServiceImpl authService;

    @PostMapping()
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto) {
        return ResponseEntity.ok().body(authService.login(loginRequestDto.username(), loginRequestDto.password()));
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody LoginRequestDto loginRequestDto) {
        return ResponseEntity.ok().body(authService.register(loginRequestDto.username(), loginRequestDto.password()));
    }

    @PostMapping("/refresh")
    public ResponseEntity<TokenDto> refreshToken(@RequestBody TokenDto tokenDto) {
        return ResponseEntity.ok().body(authService.refreshToken(tokenDto.token()));
    }
}
