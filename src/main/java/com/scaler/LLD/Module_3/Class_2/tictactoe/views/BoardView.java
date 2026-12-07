package com.scaler.LLD.Module_3.Class_2.tictactoe.views;

import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Board;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Cell;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.CellState;

/**
 * The V in MVC: turns a board into text. It only reads the model; the game never prints anything
 * itself, so the same game could be shown on a console, a web page or nowhere (in a test).
 */
public final class BoardView {
    private BoardView() {
    }

    public static String render(Board board) {
        StringBuilder out = new StringBuilder();
        int n = board.getSize();
        for (int row = 0; row < n; row++) {
            StringBuilder line = new StringBuilder("    ");
            for (int col = 0; col < n; col++) {
                Cell cell = board.getCell(row, col);
                String mark = cell.getCellState() == CellState.FILLED ? cell.getSymbol().getImage()
                        : cell.getCellState() == CellState.BLOCKED ? "#" : ".";
                line.append(col == 0 ? " " : " | ").append(mark);
            }
            out.append(line).append('\n');
            if (row < n - 1) {
                out.append("    ").append("---+".repeat(n - 1)).append("---").append('\n');
            }
        }
        return out.toString();
    }
}
