package com.VillaBooking.early.application.portIn.userPortIn;


import com.VillaBooking.early.application.dto.userDto.UserReqDto;
import com.VillaBooking.early.application.dto.userDto.UserResDto;


public interface CreateUserPortIn {
    public UserResDto execute(UserReqDto userReqDto);
}
