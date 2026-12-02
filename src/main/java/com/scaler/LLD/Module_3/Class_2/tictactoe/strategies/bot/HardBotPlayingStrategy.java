package com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.bot;

import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Board;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.BotPlayer;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Cell;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Move;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Player;
import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning.WinningStrategy;

import java.util.List;
import java.util.Optional;

/** Hard: win if it can, else block an opponent's win, else the centre, else a corner, else like Easy. */
public class HardBotPlayingStrategy implements BotPlayingStrategy {
    @Override
    public Move decideMove(Board board, BotPlayer bot, List<Player> players, List<WinningStrategy> winningStrategies) {
        Optional<Cell> choice = BotMoves.winningCell(board, bot, winningStrategies);
        for (Player opponent : players) {
            if (choice.isEmpty() && opponent != bot) {
                choice = BotMoves.winningCell(board, opponent, winningStrategies);
            }
        }
        int last = board.getSize() - 1;
        if (choice.isEmpty() && board.getSize() % 2 == 1) {
            choice = BotMoves.emptyAt(board, last / 2, last / 2);
        }
        int[][] corners = {{0, 0}, {0, last}, {last, 0}, {last, last}};
        for (int[] corner : corners) {
            if (choice.isEmpty()) {
                choice = BotMoves.emptyAt(board, corner[0], corner[1]);
            }
        }
        Cell cell = choice.orElseGet(() -> BotMoves.firstEmpty(board));
        return new Move(cell.getRow(), cell.getCol(), bot);
    }
}
