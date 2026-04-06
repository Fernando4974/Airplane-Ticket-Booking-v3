package com.VillaBooking.early.application.portIn.userPortIn;

import com.VillaBooking.early.domain.model.user.User;

public interface FindUserByIdPortIn {
    User execute(Long id);
}
