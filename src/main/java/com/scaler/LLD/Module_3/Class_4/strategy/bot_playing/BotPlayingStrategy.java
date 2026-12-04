package com.scaler.LLD.Module_3.Class_4.strategy.bot_playing;

import com.scaler.LLD.Module_3.Class_4.model.Board;
import com.scaler.LLD.Module_3.Class_4.model.Move;
import com.scaler.LLD.Module_3.Class_4.model.player.Player;

/**
 * How a bot picks its move. It gets the board AND the bot it's playing for: from the board alone you
 * can't tell which marks are the bot's own (the same board can be X's turn in one game and O's in
 * another). Returns a Move with the player left null -- BotPlayer sets it.
 */
public interface BotPlayingStrategy {
    Move makeMove(Board board, Player bot);
}
