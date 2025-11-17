package com.example.wordleapi.service;

import com.example.wordleapi.dto.LoginResponseDto;
import com.example.wordleapi.dto.TokenDto;

public interface AuthService {
    LoginResponseDto login(String username, String password);
    String register(String username, String password);
    TokenDto refreshToken(String refreshToken);
}
