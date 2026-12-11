package com.scaler.LLD.Module_3.Class_4.model;

import com.scaler.LLD.Module_3.Class_4.model.enums.CellState;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private final int size;
    private final List<List<Cell>> cells;

    public Board(int size) {
        this.size = size;
        cells = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            cells.add(new ArrayList<>());
            for (int j = 0; j < size; j++) {
                cells.get(i).add(new Cell(i, j));
            }
        }
    }

    public int getSize() {
        return size;
    }

    public List<List<Cell>> getCells() {
        return cells;
    }

    public void printBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                this.cells.get(i).get(j).printCell();
            }
            System.out.print("|\n");
        }
    }

    /** Places the move on the board. Throws IllegalStateException for a cell off the board or already filled. */
    public void updateBoard(Move move) {
        int row = move.getCell().getRow();
        int col = move.getCell().getCol();

        if (row >= size || row < 0 || col >= size || col < 0) {
            throw new IllegalStateException("Moves are Invalid on a Out of Bounds");
        }

        if (cells.get(row).get(col).getCellState().equals(CellState.FILLED)) {
            throw new IllegalStateException("You Can't Make a Move on a FILLED Cell");
        }

        cells.get(row).set(col, move.getCell());
        cells.get(row).get(col).setCellState(CellState.FILLED);
        cells.get(row).get(col).setPlayer(move.getPlayer());
    }

    public boolean isDraw() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (this.cells.get(i).get(j).getCellState().equals(CellState.EMPTY)) {
                    return false;
                }
            }
        }
        return true;
    }
}
