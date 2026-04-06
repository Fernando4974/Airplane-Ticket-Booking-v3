package com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres;

import com.VillaBooking.early.domain.model.user.User;
import com.VillaBooking.early.domain.portOut.UserRepositoryPortOut;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.entities.UserEntity;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.mapper.UserPersistenceMapper;
import com.VillaBooking.early.infrastructure.adapter.output.persistence.postgres.repository.UserJpaRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Profile("prod")
@Repository

public class UserPersistenceAdapter implements UserRepositoryPortOut {

    private final UserJpaRepository userJpaRepository;

    public UserPersistenceAdapter(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
//        System.out.println(">>> SE INSTANCIÓ EL ADAPTADOR. ¿REPO ES NULL?: " + (userJpaRepository == null));
    }

    @Override
    public  User save(User user) {
        UserEntity userToSave = UserPersistenceMapper.toEntity(user);
        UserEntity userSaved = userJpaRepository.save(userToSave);
        return UserPersistenceMapper.toDomain(userSaved);
    }

    @Override
    public  Optional<User> findById(Long id) {
        return this.userJpaRepository.findById(id).map(UserPersistenceMapper::toDomain);
    }

    @Override
    public  Optional<User> findByEmail(String email) {
        System.out.println(">>> BUSCANDO POR EMAIL. ESTADO DEL REPO: " + (this.userJpaRepository != null));
        return this.userJpaRepository.findByEmail(email).map(UserPersistenceMapper::toDomain);
    }
}
