package com.VillaBooking.early.infrastructure.adapter.input.rest.controllers;

import com.VillaBooking.early.application.dto.userDto.UserReqDto;
import com.VillaBooking.early.application.dto.userDto.UserReqLoginDto;
import com.VillaBooking.early.application.dto.userDto.UserResDto;
import com.VillaBooking.early.application.dto.userDto.UserResLoginDto;
import com.VillaBooking.early.application.portIn.userPortIn.CreateUserPortIn;
import com.VillaBooking.early.application.portIn.userPortIn.UserLoginPortIn;
import com.VillaBooking.early.infrastructure.adapter.input.apiConfig.ApiResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@AllArgsConstructor
public class UserController {
    public final CreateUserPortIn createUserPortIn;
    public final UserLoginPortIn userLoginPortIn;

    @PostMapping("/save")
    public final ResponseEntity<ApiResponse<UserResDto>>
    createUser(@RequestBody UserReqDto userReqDto){

        UserResDto userResDto = this.createUserPortIn.execute(userReqDto);

        ApiResponse<UserResDto> response = ApiResponse.<UserResDto>builder()
                .data(userResDto).status(HttpStatus.CREATED.value()).message("User has been created").build();

        return new ResponseEntity<>(response,HttpStatus.CREATED);
    };
    @PostMapping("/login")
    public final ResponseEntity<ApiResponse<UserResLoginDto>>
    login(@RequestBody UserReqLoginDto userReqLoginDto){

        UserResLoginDto userResLoginDto = this.userLoginPortIn.execute(userReqLoginDto);

        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.AUTHORIZATION, "Bearer" + userResLoginDto.token());
        headers.add(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.AUTHORIZATION);

        ApiResponse<UserResLoginDto>response= ApiResponse.<UserResLoginDto>builder()
                .data(userResLoginDto).status(HttpStatus.OK.value()).message("Login successful").build();
        return new ResponseEntity<>(response,headers,HttpStatus.OK);
    }
}
