package com.scaler.Splitwise.dto.response;

import com.scaler.Splitwise.model.Expense;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class SettleUpResponseDTO {
    private List<Expense> settlements;
}
