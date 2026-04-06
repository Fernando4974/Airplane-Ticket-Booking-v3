package com.VillaBooking.early.application.mapper.userMapper;

import com.VillaBooking.early.application.dto.userDto.UserResDto;
import com.VillaBooking.early.domain.model.user.User;

public class UserResMapper {
    public static UserResDto toResponse (User user){
        return new UserResDto(
                user.getId(),
                user.getName(),
                user.getEmail().value(),
                user.getCreateDate()
        );
    }
}
