package com.scaler.Splitwise.strategy;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * The one place that picks a strategy. Both strategies are beans, so a
 * service can't simply ask Spring for "the" SettleUpStrategy any more.
 */
@Component
@RequiredArgsConstructor
public class SettleUpStrategyFactory {
    private final HeapSettleUp heapSettleUp;
    private final ChainSettleUp chainSettleUp;

    public SettleUpStrategy getStrategy(SettleUpStrategyType type) {
        return switch (type) {
            case HEAP -> heapSettleUp;
            case CHAIN -> chainSettleUp;
        };
    }
}
