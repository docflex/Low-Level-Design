package com.scaler.LLD.Module_3.Class_2.tictactoe.models;

import java.util.ArrayList;
import java.util.List;

/** An N x N grid of cells (requirement 1). Game ◆── Board ◆── Cell. */
public class Board {
    private final int size;
    private final List<List<Cell>> cells;

    public Board(int size) {
        this.size = size;
        this.cells = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            List<Cell> cellRow = new ArrayList<>();
            for (int col = 0; col < size; col++) {
                cellRow.add(new Cell(row, col));
            }
            cells.add(cellRow);
        }
    }

    private Board(int size, List<List<Cell>> cells) {
        this.size = size;
        this.cells = cells;
    }

    public Cell getCell(int row, int col) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            throw new IllegalArgumentException("(" + row + ", " + col + ") is outside the " + size + "x" + size + " board");
        }
        return cells.get(row).get(col);
    }

    public List<Cell> emptyCells() {
        List<Cell> empty = new ArrayList<>();
        for (List<Cell> row : cells) {
            for (Cell cell : row) {
                if (cell.getCellState() == CellState.EMPTY) {
                    empty.add(cell);
                }
            }
        }
        return empty;
    }

    public boolean isFull() {
        return emptyCells().isEmpty();
    }

    /** A deep copy: N x N new cells. Used for snapshots (undo) and for bots trying out moves. */
    public Board copy() {
        List<List<Cell>> copied = new ArrayList<>();
        for (List<Cell> row : cells) {
            List<Cell> copiedRow = new ArrayList<>();
            for (Cell cell : row) {
                copiedRow.add(cell.copy());
            }
            copied.add(copiedRow);
        }
        return new Board(size, copied);
    }

    public int getSize() {
        return size;
    }
}
