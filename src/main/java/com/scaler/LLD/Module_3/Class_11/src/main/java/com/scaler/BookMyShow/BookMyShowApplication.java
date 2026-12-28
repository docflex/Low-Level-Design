package com.scaler.BookMyShow;

import com.scaler.BookMyShow.controller.UserController;
import com.scaler.BookMyShow.dto.request.LoginRequestDTO;
import com.scaler.BookMyShow.dto.request.SignUpRequestDTO;
import com.scaler.BookMyShow.dto.response.SignUpResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * CommandLineRunner: run() is called once, right after the application has
 * started -- a quick way to call the controllers before there are endpoints.
 */
@SpringBootApplication
@RequiredArgsConstructor
public class BookMyShowApplication implements CommandLineRunner {

    private final UserController userController;

    public static void main(String[] args) {
        SpringApplication.run(BookMyShowApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        SignUpRequestDTO requestDTO = new SignUpRequestDTO();
        requestDTO.setEmail("ABC123@email.com");
        requestDTO.setPassword("Password");

        // A second run against the same database prints FAILED, userId 0:
        // the email is already taken.
        SignUpResponseDTO signUp = userController.signUp(requestDTO);
        System.out.println("Sign up: " + signUp.getStatus()
                + ", userId " + signUp.getUserId());

        for (String password : new String[]{"Password", "password"}) {
            LoginRequestDTO login = new LoginRequestDTO();
            login.setEmail("ABC123@email.com");
            login.setPassword(password);
            System.out.println("Login with \"" + password + "\": "
                    + userController.login(login).getStatus());
        }
    }
}
