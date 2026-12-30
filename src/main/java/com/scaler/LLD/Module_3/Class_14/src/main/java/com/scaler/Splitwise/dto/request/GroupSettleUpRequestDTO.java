package com.scaler.Splitwise.dto.request;

import com.scaler.Splitwise.strategy.SettleUpStrategyType;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class GroupSettleUpRequestDTO {
    private int groupId;
    private SettleUpStrategyType strategy = SettleUpStrategyType.HEAP;
}
