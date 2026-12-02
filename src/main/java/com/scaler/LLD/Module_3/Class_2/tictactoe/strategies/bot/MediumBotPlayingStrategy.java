package com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.bot;

import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Board;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.BotPlayer;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Cell;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Move;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Player;
import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning.WinningStrategy;

import java.util.List;

/** Medium: takes a winning cell if it has one, otherwise plays like Easy. */
public class MediumBotPlayingStrategy implements BotPlayingStrategy {
    @Override
    public Move decideMove(Board board, BotPlayer bot, List<Player> players, List<WinningStrategy> winningStrategies) {
        Cell cell = BotMoves.winningCell(board, bot, winningStrategies).orElseGet(() -> BotMoves.firstEmpty(board));
        return new Move(cell.getRow(), cell.getCol(), bot);
    }
}
