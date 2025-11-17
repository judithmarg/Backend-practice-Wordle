package com.example.wordleapi.dto;

public record LoginResponseDto(
        String accessToken,
        String refreshToken
) {
}
