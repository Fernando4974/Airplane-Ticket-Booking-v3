package com.VillaBooking.early.application.mapper.userMapper;

import com.VillaBooking.early.application.dto.userDto.UserReqDto;
import com.VillaBooking.early.application.exception.UserException;
import com.VillaBooking.early.domain.model.user.User;
import com.VillaBooking.early.domain.model.user.UserEmail;
import com.VillaBooking.early.domain.model.user.UserPassword;

public class UserReqMapper {
    public static User toDomain (UserReqDto dto){
        if (dto == null) throw  new UserException("User Request Dto is NULL");
        return new User(
                dto.name(),
                new UserEmail(dto.email()),
                new UserPassword(dto.password())

        );
    }
}
