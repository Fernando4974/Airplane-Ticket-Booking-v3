package com.VillaBooking.early.domain.model.user;

import com.VillaBooking.early.domain.exceptions.UserException;
import lombok.Getter;
import java.time.LocalDateTime;

@Getter
public class User {
    private Long id;
    private String name;
    private UserEmail email;
    private UserPassword password;
    private LocalDateTime createDate;

    // Constructor para NUEVOS usuarios
    public User(String name, UserEmail email, UserPassword password) {
        validateField(name, "Name");

        this.name = name;
        this.email = email;
        this.password = password;
        this.createDate = LocalDateTime.now(); // Se genera en la creación
    }

    // Constructor para usuarios EXISTENTES
    public User(Long id, String name,  UserEmail email, UserPassword password, LocalDateTime createDate) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.createDate = createDate;
    }

    private void validateField(String value, String field) {
        if (value == null || value.isBlank() || value.length() > 30) {
            throw new UserException(field + " is empty or too long (max 30)");
        }
    }
}