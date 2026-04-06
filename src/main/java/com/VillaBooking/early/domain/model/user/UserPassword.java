package com.VillaBooking.early.domain.model.user;

import com.VillaBooking.early.domain.exceptions.UserException;

public record UserPassword(String value) {
    public UserPassword{
        if (value.isBlank()){
            throw new UserException("Password required");
        }
        if(value.length() < 6){
            throw new UserException("Password is too short");
        }

    }
}
