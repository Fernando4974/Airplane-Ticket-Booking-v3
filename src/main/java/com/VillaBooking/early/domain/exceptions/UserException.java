package com.VillaBooking.early.domain.exceptions;

import com.VillaBooking.early.application.exception.BusinessException;

public class UserException extends BusinessException {
    public UserException(String message) {
        super("User Exception:" + message);
    }
}
