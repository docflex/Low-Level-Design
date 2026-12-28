package com.scaler.BookMyShow.dto.response;

import com.scaler.BookMyShow.model.enums.SignUpResponseStatus;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SignUpResponseDTO {
    private long userId;
    private SignUpResponseStatus status;
}
