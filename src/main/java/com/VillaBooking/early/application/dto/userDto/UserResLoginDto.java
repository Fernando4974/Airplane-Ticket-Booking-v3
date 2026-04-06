package com.VillaBooking.early.application.dto.userDto;

public record UserResLoginDto(
        Long userId,
        String token,
        String message
) {}
