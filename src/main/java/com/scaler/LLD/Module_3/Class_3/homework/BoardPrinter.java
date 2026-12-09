package com.scaler.LLD.Module_3.Class_3.homework;

import com.scaler.LLD.Module_3.Class_3.model.Board;
import com.scaler.LLD.Module_3.Class_3.model.Cell;
import com.scaler.LLD.Module_3.Class_3.model.enums.CellState;

import java.util.List;

/** Prints the board. Kept out of the model classes: drawing is the view's job. */
final class BoardPrinter {
    private BoardPrinter() {
    }

    static void print(Board board) {
        for (List<Cell> row : board.getCells()) {
            StringBuilder line = new StringBuilder("     ");
            for (Cell cell : row) {
                line.append(cell.getCellState() == CellState.FILLED ? cell.getPlayer().getSymbol().getCharacter() : '.')
                        .append(' ');
            }
            System.out.println(line);
        }
    }
}
