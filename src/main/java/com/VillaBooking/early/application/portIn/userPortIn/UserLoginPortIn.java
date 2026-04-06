package com.VillaBooking.early.application.portIn.userPortIn;

import com.VillaBooking.early.application.dto.userDto.UserReqLoginDto;
import com.VillaBooking.early.application.dto.userDto.UserResLoginDto;

public interface UserLoginPortIn {
    UserResLoginDto execute(UserReqLoginDto userReqLoginDto);
}
