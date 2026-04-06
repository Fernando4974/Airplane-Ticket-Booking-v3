package com.VillaBooking.early.domain.portOut;

import com.VillaBooking.early.domain.model.user.User;

import java.util.Optional;

public interface UserRepositoryPortOut {
    public User save(User user);
    public Optional<User> findById(Long id);
    public Optional<User> findByEmail(String email);
}
