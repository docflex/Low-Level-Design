package com.scaler.LLD.Module_3.Class_3.homework;

import com.scaler.LLD.Module_3.Class_3.model.Board;
import com.scaler.LLD.Module_3.Class_3.model.Move;
import com.scaler.LLD.Module_3.Class_3.model.player.Player;
import com.scaler.LLD.Module_3.Class_3.strategy.WinningStrategy;

import java.util.HashMap;
import java.util.Map;

/**
 * Homework solution: only two diagonals, so only two count maps.
 *  main diagonal: row == col          anti-diagonal: row + col == N - 1
 * A cell can be on both (the centre of an odd board), so both checks run.
 */
public class DiagonalWinningStrategy implements WinningStrategy {
    private final Map<Player, Integer> mainDiagonal = new HashMap<>();
    private final Map<Player, Integer> antiDiagonal = new HashMap<>();
    private final int boardSize;

    public DiagonalWinningStrategy(int boardSize) {
        this.boardSize = boardSize;
    }

    @Override
    public boolean checkWinner(Move move, Board board) {
        int row = move.getCell().getRow();
        int col = move.getCell().getCol();
        Player player = move.getPlayer();
        boolean won = false;
        if (row == col) {
            won = mainDiagonal.merge(player, 1, Integer::sum) == boardSize;
        }
        if (row + col == boardSize - 1) {
            won |= antiDiagonal.merge(player, 1, Integer::sum) == boardSize;
        }
        return won;
    }
}
