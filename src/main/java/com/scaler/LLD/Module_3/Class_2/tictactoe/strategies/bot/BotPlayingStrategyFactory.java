package com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.bot;

import com.scaler.LLD.Module_3.Class_2.tictactoe.models.BotDifficultyLevel;

/** Factory: difficulty level -> the strategy that plays at that level. */
public class BotPlayingStrategyFactory {
    private BotPlayingStrategyFactory() {
    }

    public static BotPlayingStrategy get(BotDifficultyLevel level) {
        return switch (level) {
            case EASY -> new EasyBotPlayingStrategy();
            case MEDIUM -> new MediumBotPlayingStrategy();
            case HARD -> new HardBotPlayingStrategy();
        };
    }
}
