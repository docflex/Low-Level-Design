package com.scaler.LLD.Module_3.Class_4.model.player;

import com.scaler.LLD.Module_3.Class_4.factory.BotPlayingStrategyFactory;
import com.scaler.LLD.Module_3.Class_4.model.Board;
import com.scaler.LLD.Module_3.Class_4.model.Move;
import com.scaler.LLD.Module_3.Class_4.model.Symbol;
import com.scaler.LLD.Module_3.Class_4.model.enums.BotPlayingStrategyLevel;
import com.scaler.LLD.Module_3.Class_4.model.enums.PlayerType;
import com.scaler.LLD.Module_3.Class_4.strategy.bot_playing.BotPlayingStrategy;

/**
 * A bot asks its strategy (picked by the factory from the level) for a move. The strategy also needs
 * to know WHO it is playing for -- a board alone doesn't say which marks are the bot's own -- so the
 * bot passes itself in. The strategy returns a move with no player; the bot sets itself as the player.
 */
public class BotPlayer extends Player {

    private final BotPlayingStrategy botPlayingStrategy;
    private final BotPlayingStrategyLevel botPlayingStrategyLevel;

    public BotPlayer(String name, int playerId, Symbol symbol, BotPlayingStrategyLevel level) {
        super(name, playerId, symbol, PlayerType.BOT);
        this.botPlayingStrategyLevel = level;
        this.botPlayingStrategy = BotPlayingStrategyFactory.getBotPlayingStrategy(level);
    }

    @Override
    public Move makeMove(Board board) {
        Move move = botPlayingStrategy.makeMove(board, this);
        move.setPlayer(this);
        System.out.println("  " + getName() + " (" + botPlayingStrategyLevel + ") plays ("
                + move.getCell().getRow() + ", " + move.getCell().getCol() + ")");
        return move;
    }

    public BotPlayingStrategyLevel getBotPlayingStrategyLevel() {
        return botPlayingStrategyLevel;
    }
}
