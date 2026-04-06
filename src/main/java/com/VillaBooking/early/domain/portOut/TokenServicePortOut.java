package com.VillaBooking.early.domain.portOut;

import com.VillaBooking.early.domain.model.user.User;

public interface TokenServicePortOut {
    String generateToken(User user);
    boolean validateToken(String token);
    String getUsernameFromToken(String token);
}
