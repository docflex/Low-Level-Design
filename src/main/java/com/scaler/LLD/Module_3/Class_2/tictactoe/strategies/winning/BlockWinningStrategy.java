package com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning;

import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Board;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Move;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Symbol;

/**
 * A new rule added later: a full 2x2 block of the same symbol anywhere also wins.
 * Adding it needed this class only -- Game didn't change.
 */
public class BlockWinningStrategy implements WinningStrategy {
    @Override
    public boolean isWinningMove(Board board, Move move) {
        int n = board.getSize();
        Symbol symbol = move.getPlayer().getSymbol();
        for (int top = move.getRow() - 1; top <= move.getRow(); top++) {
            for (int left = move.getCol() - 1; left <= move.getCol(); left++) {
                if (top < 0 || left < 0 || top + 1 >= n || left + 1 >= n) {
                    continue;
                }
                if (board.getCell(top, left).has(symbol) && board.getCell(top, left + 1).has(symbol)
                        && board.getCell(top + 1, left).has(symbol) && board.getCell(top + 1, left + 1).has(symbol)) {
                    return true;
                }
            }
        }
        return false;
    }
}
