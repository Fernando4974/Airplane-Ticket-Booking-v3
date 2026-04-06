package com.VillaBooking.early.application.portIn.userPortIn;


import com.VillaBooking.early.application.dto.userDto.UserResDto;

public interface FindUserByEmailPorIn{
    UserResDto execute(String email);
}
