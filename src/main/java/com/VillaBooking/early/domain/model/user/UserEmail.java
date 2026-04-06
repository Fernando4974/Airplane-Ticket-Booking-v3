package com.VillaBooking.early.domain.model.user;

import com.VillaBooking.early.domain.exceptions.UserException;

public record UserEmail(String value) {

    public static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";


    public UserEmail{
        if (
                value == null ||
                value.isBlank() ||
                value.length() > 50 ||
                !value.matches(EMAIL_REGEX)
                ){
            throw new UserException("Email error");
        }

    }
}

