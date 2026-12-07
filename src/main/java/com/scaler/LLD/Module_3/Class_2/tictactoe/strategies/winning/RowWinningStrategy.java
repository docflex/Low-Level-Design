package com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning;

import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Board;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Move;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Symbol;

/** The whole row of the last move has the mover's symbol. */
public class RowWinningStrategy implements WinningStrategy {
    @Override
    public boolean isWinningMove(Board board, Move move) {
        Symbol symbol = move.getPlayer().getSymbol();
        for (int col = 0; col < board.getSize(); col++) {
            if (!board.getCell(move.getRow(), col).has(symbol)) {
                return false;
            }
        }
        return true;
    }
}
