package com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.bot;

import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Board;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Cell;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.CellState;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Move;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Player;
import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning.WinningStrategy;

import java.util.List;
import java.util.Optional;

/** Shared building blocks for the bot strategies. */
final class BotMoves {
    private BotMoves() {
    }

    static Cell firstEmpty(Board board) {
        return board.emptyCells().get(0);
    }

    /** Tries every empty cell on a copy of the board: would `player` win by playing there? */
    static Optional<Cell> winningCell(Board board, Player player, List<WinningStrategy> rules) {
        for (Cell cell : board.emptyCells()) {
            Board trial = board.copy();
            trial.getCell(cell.getRow(), cell.getCol()).fill(player.getSymbol());
            Move move = new Move(cell.getRow(), cell.getCol(), player);
            if (rules.stream().anyMatch(rule -> rule.isWinningMove(trial, move))) {
                return Optional.of(cell);
            }
        }
        return Optional.empty();
    }

    static Optional<Cell> emptyAt(Board board, int row, int col) {
        Cell cell = board.getCell(row, col);
        return cell.getCellState() == CellState.EMPTY ? Optional.of(cell) : Optional.empty();
    }
}
