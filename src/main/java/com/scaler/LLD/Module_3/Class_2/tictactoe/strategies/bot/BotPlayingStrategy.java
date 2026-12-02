package com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.bot;

import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Board;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.BotPlayer;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Move;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Player;
import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning.WinningStrategy;

import java.util.List;

/** Requirement 5: how a bot picks its move depends on its difficulty level. */
public interface BotPlayingStrategy {
    Move decideMove(Board board, BotPlayer bot, List<Player> players, List<WinningStrategy> winningStrategies);
}
