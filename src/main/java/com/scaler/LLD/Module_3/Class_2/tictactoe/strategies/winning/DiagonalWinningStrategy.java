package com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning;

import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Board;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Move;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Symbol;

/** The main diagonal (row == col) or the anti-diagonal (row + col == N - 1) through the last move. */
public class DiagonalWinningStrategy implements WinningStrategy {
    @Override
    public boolean isWinningMove(Board board, Move move) {
        int n = board.getSize();
        Symbol symbol = move.getPlayer().getSymbol();
        boolean mainDiagonal = move.getRow() == move.getCol();
        boolean antiDiagonal = move.getRow() + move.getCol() == n - 1;
        boolean mainWins = mainDiagonal;
        boolean antiWins = antiDiagonal;
        for (int i = 0; i < n; i++) {
            mainWins &= board.getCell(i, i).has(symbol);
            antiWins &= board.getCell(i, n - 1 - i).has(symbol);
        }
        return mainWins || antiWins;
    }
}
