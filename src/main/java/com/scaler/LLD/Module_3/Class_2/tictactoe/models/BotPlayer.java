package com.scaler.LLD.Module_3.Class_2.tictactoe.models;

import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.bot.BotPlayingStrategy;
import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.bot.BotPlayingStrategyFactory;
import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning.WinningStrategy;

import java.util.List;

/** A bot decides its own moves. HOW it decides is a Strategy, picked by a factory from its level. */
public class BotPlayer extends Player {
    private final BotDifficultyLevel difficultyLevel;
    private final BotPlayingStrategy playingStrategy;

    public BotPlayer(String name, Symbol symbol, BotDifficultyLevel difficultyLevel) {
        super(name, symbol, PlayerType.BOT);
        this.difficultyLevel = difficultyLevel;
        this.playingStrategy = BotPlayingStrategyFactory.get(difficultyLevel);
    }

    /** board is a copy, so the strategy can try moves on it freely. */
    public Move decideMove(Board board, List<Player> players, List<WinningStrategy> winningStrategies) {
        return playingStrategy.decideMove(board, this, players, winningStrategies);
    }

    public BotDifficultyLevel getDifficultyLevel() {
        return difficultyLevel;
    }

    @Override
    public String toString() {
        return super.toString() + " [" + difficultyLevel + " bot]";
    }
}
