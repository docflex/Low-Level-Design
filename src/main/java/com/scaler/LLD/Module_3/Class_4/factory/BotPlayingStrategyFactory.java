package com.scaler.LLD.Module_3.Class_4.factory;

import com.scaler.LLD.Module_3.Class_4.model.enums.BotPlayingStrategyLevel;
import com.scaler.LLD.Module_3.Class_4.strategy.bot_playing.BotPlayingStrategy;
import com.scaler.LLD.Module_3.Class_4.strategy.bot_playing.EasyBot;
import com.scaler.LLD.Module_3.Class_4.strategy.bot_playing.HardBot;
import com.scaler.LLD.Module_3.Class_4.strategy.bot_playing.MediumBot;

import java.util.EnumMap;
import java.util.Map;

/**
 * Factory: difficulty level -> bot engine. One shared instance per level is safe because the
 * strategies keep no state between moves.
 */
public class BotPlayingStrategyFactory {

    private static final Map<BotPlayingStrategyLevel, BotPlayingStrategy> strategyRegistry =
            new EnumMap<>(BotPlayingStrategyLevel.class);

    static {
        strategyRegistry.put(BotPlayingStrategyLevel.EASY, new EasyBot());
        strategyRegistry.put(BotPlayingStrategyLevel.MEDIUM, new MediumBot());
        strategyRegistry.put(BotPlayingStrategyLevel.HARD, new HardBot());
    }

    public static BotPlayingStrategy getBotPlayingStrategy(BotPlayingStrategyLevel level) {
        BotPlayingStrategy strategy = level == null ? null : strategyRegistry.get(level);
        if (strategy == null) {
            throw new IllegalArgumentException("No bot strategy for level " + level);
        }
        return strategy;
    }
}
