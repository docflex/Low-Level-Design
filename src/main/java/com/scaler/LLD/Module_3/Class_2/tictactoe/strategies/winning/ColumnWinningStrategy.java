package com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning;

import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Board;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Move;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Symbol;

/** The whole column of the last move has the mover's symbol. */
public class ColumnWinningStrategy implements WinningStrategy {
    @Override
    public boolean isWinningMove(Board board, Move move) {
        Symbol symbol = move.getPlayer().getSymbol();
        for (int row = 0; row < board.getSize(); row++) {
            if (!board.getCell(row, move.getCol()).has(symbol)) {
                return false;
            }
        }
        return true;
    }
}
