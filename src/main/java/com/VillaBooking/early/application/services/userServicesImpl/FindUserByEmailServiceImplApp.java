package com.VillaBooking.early.application.services.userServicesImpl;

import com.VillaBooking.early.application.dto.userDto.UserResDto;
import com.VillaBooking.early.application.exception.UserException;
import com.VillaBooking.early.application.portIn.userPortIn.FindUserByEmailPorIn;
import com.VillaBooking.early.domain.model.user.User;
import com.VillaBooking.early.domain.model.user.UserEmail;
import com.VillaBooking.early.domain.portOut.UserRepositoryPortOut;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class FindUserByEmailServiceImplApp implements FindUserByEmailPorIn {
  public final UserRepositoryPortOut userRepositoryPortOut;

    @Override
    public UserResDto execute(String email) {
        if (email == null) throw new UserException("Email null");

        try {
            UserEmail userEmail = new UserEmail(email);
            User user = this.userRepositoryPortOut.findByEmail(userEmail.value()).orElseThrow(() ->
                    new UserException("Email not found"));

        }catch(Exception e){
            throw new UserException(e.getMessage());
        }

        return null;
    }
}
