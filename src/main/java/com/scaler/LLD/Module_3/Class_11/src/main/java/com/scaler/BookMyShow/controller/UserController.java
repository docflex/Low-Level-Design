package com.scaler.BookMyShow.controller;

import com.scaler.BookMyShow.dto.request.LoginRequestDTO;
import com.scaler.BookMyShow.dto.request.SignUpRequestDTO;
import com.scaler.BookMyShow.dto.response.LoginResponseDTO;
import com.scaler.BookMyShow.dto.response.SignUpResponseDTO;
import com.scaler.BookMyShow.model.User;
import com.scaler.BookMyShow.model.enums.LoginResponseStatus;
import com.scaler.BookMyShow.model.enums.SignUpResponseStatus;
import com.scaler.BookMyShow.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    public SignUpResponseDTO signUp(SignUpRequestDTO request) {
        SignUpResponseDTO response = new SignUpResponseDTO();

        try {
            User user = userService.signUp(request.getEmail(), request.getPassword());
            response.setUserId(user.getId());
            response.setStatus(SignUpResponseStatus.SUCCESS);
        } catch (Exception e) {
            response.setStatus(SignUpResponseStatus.FAILED);
        }

        return response;
    }

    public LoginResponseDTO login(LoginRequestDTO request) {
        LoginResponseDTO response = new LoginResponseDTO();

        try {
            User user = userService.login(request.getEmail(), request.getPassword());
            response.setUserId(user.getId());
            response.setStatus(LoginResponseStatus.SUCCESS);
        } catch (Exception e) {
            response.setStatus(LoginResponseStatus.FAILED);
        }

        return response;
    }
}
