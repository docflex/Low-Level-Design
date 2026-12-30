package com.scaler.Splitwise.dto.request;

import com.scaler.Splitwise.strategy.SettleUpStrategyType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserSettleUpRequestDTO {
    private int userId;
    private SettleUpStrategyType strategy = SettleUpStrategyType.HEAP;
}
