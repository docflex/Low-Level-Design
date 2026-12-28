package com.scaler.BookMyShow.dto.response;

import com.scaler.BookMyShow.model.enums.LoginResponseStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponseDTO {
    private long userId;
    private LoginResponseStatus status;
}
