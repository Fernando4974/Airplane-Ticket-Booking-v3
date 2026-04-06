package com.VillaBooking.early.application.services.userServicesImpl;

import com.VillaBooking.early.application.dto.userDto.UserReqDto;
import com.VillaBooking.early.application.dto.userDto.UserResDto;
import com.VillaBooking.early.application.exception.UserException;
import com.VillaBooking.early.application.mapper.userMapper.UserReqMapper;
import com.VillaBooking.early.application.mapper.userMapper.UserResMapper;
import com.VillaBooking.early.application.portIn.userPortIn.CreateUserPortIn;
import com.VillaBooking.early.domain.model.user.User;
import com.VillaBooking.early.domain.portOut.PasswordEncoderPortOut;
import com.VillaBooking.early.domain.portOut.UserRepositoryPortOut;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CreateUserServiceImplApp implements CreateUserPortIn {
    private final UserRepositoryPortOut userRepositoryPotOut;
    private final PasswordEncoderPortOut passwordEncoderPortOut;
    @Override
    public UserResDto execute(UserReqDto userReqDto) {

        this.userRepositoryPotOut.findByEmail(userReqDto.email()).ifPresent(
                user-> {
                    throw new UserException("Email " + userReqDto.email() + "is already exist");
                });
        String passwordHash = this.passwordEncoderPortOut.encode(userReqDto.password());

        UserReqDto encrypted = new UserReqDto(
                userReqDto.name(),
                userReqDto.email(),
                passwordHash
        );
        User userDomain = UserReqMapper.toDomain(encrypted);
        User userSaved = userRepositoryPotOut.save(userDomain);

        return UserResMapper.toResponse(userSaved);
    }
}
