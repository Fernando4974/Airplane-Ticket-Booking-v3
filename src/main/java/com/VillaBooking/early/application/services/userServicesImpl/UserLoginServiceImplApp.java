package com.VillaBooking.early.application.services.userServicesImpl;

import com.VillaBooking.early.application.dto.userDto.UserReqLoginDto;
import com.VillaBooking.early.application.dto.userDto.UserResLoginDto;
import com.VillaBooking.early.application.exception.UserException;
import com.VillaBooking.early.application.portIn.userPortIn.UserLoginPortIn;
import com.VillaBooking.early.domain.model.user.User;
import com.VillaBooking.early.domain.model.user.UserEmail;
import com.VillaBooking.early.domain.portOut.PasswordEncoderPortOut;
import com.VillaBooking.early.domain.portOut.TokenServicePortOut;
import com.VillaBooking.early.domain.portOut.UserRepositoryPortOut;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserLoginServiceImplApp implements UserLoginPortIn {

    public final UserRepositoryPortOut userRepositoryPortOut;
    public final PasswordEncoderPortOut passwordEncoderPortOut;
    private final TokenServicePortOut tokenServicePortOut;

    @Override
    public final UserResLoginDto execute(UserReqLoginDto userReqLoginDto) {
        if (userReqLoginDto.email() == null || userReqLoginDto.password() == null)
        {throw new  UserException("Req Dto Fail");}


            UserEmail email = new UserEmail(userReqLoginDto.email());
            User user = this.userRepositoryPortOut.findByEmail(email.value()).orElseThrow(()-> new UserException("Invalid Credentials"));

            boolean passwordsMatch = this.passwordEncoderPortOut.matches(
                    userReqLoginDto.password(),
                    user.getPassword().value());
            if (!passwordsMatch) throw new UserException("Invalid Credential");

            String token = this.tokenServicePortOut.generateToken(user);
            return new UserResLoginDto(user.getId(),token,"Login successful");





    }
}
