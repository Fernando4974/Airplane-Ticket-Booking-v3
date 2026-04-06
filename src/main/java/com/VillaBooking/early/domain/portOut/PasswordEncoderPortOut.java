package com.VillaBooking.early.domain.portOut;

public interface PasswordEncoderPortOut {
    String encode(String rawPassword);
    boolean matches(String rawPassword, String encodedPassword);
}
