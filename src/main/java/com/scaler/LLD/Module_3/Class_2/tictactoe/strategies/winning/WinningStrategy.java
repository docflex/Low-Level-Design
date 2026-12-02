package com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning;

import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Board;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Move;

/**
 * Requirement 6: the winning rules are configurable. Each rule only looks at the lines through the
 * last move, so a check is O(N) instead of scanning the whole board.
 */
public interface WinningStrategy {
    boolean isWinningMove(Board board, Move move);
}
