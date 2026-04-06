package com.VillaBooking.early.application.dto.userDto;

import java.time.LocalDateTime;

public record UserResDto(
        Long id,
        String name,
        String email,
        LocalDateTime createDate
) {}
