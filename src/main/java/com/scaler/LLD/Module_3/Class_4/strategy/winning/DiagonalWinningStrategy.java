package com.scaler.LLD.Module_3.Class_4.strategy.winning;

import com.scaler.LLD.Module_3.Class_4.model.Board;
import com.scaler.LLD.Module_3.Class_4.model.Move;
import com.scaler.LLD.Module_3.Class_4.model.player.Player;

import java.util.HashMap;
import java.util.Map;

/**
 * Only two diagonals, so two count maps:
 *   main diagonal:  row == col             (0,0), (1,1), ..., (N-1, N-1)
 *   anti-diagonal:  row + col == N - 1     (0, N-1), (1, N-2), ..., (N-1, 0)
 * The centre of an odd board is on both, so both checks run for every move.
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
        if (board.getSize() != boardSize) {
            throw new IllegalStateException("this strategy was built for a " + boardSize + "x" + boardSize
                    + " board, not " + board.getSize() + "x" + board.getSize());
        }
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
