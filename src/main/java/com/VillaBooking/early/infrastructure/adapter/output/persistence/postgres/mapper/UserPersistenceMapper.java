package com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.mapper;

import com.VillaBooking.early.domain.model.user.User;
import com.VillaBooking.early.domain.model.user.UserEmail;
import com.VillaBooking.early.domain.model.user.UserPassword;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.entities.UserEntity;

public class UserPersistenceMapper {
    public static UserEntity toEntity(User user){
        if (user == null) return null;
        return new UserEntity(
                user.getId(),
                user.getName(),
                user.getEmail().value(),
                user.getPassword().value(),
                user.getCreateDate()
        );
    }
    public static User toDomain(UserEntity entity) {
        if (entity == null) return null;

        return new User(
                entity.getId(),
                entity.getName(),
                new UserEmail(entity.getEmail()),
                new UserPassword(entity.getPassword()),
                entity.getCreateDate()
        );
    }
}
