package com.VillaBooking.early.application.services.userServicesImpl;

import com.VillaBooking.early.application.exception.UserException;
import com.VillaBooking.early.application.portIn.userPortIn.FindUserByIdPortIn;
import com.VillaBooking.early.domain.model.user.User;
import com.VillaBooking.early.domain.portOut.UserRepositoryPortOut;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class FindUserByIdServiceImplApp implements FindUserByIdPortIn {
    public  final UserRepositoryPortOut userRepositoryPortOut;
    @Override
    public User execute(Long id) {

        return this.userRepositoryPortOut.findById(id).orElseThrow(
                ()-> new UserException("User id#:"+ id + " not found")

        );
    }
}
