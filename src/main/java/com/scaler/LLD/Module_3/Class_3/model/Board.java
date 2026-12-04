package com.scaler.LLD.Module_3.Class_3.model;

import java.util.ArrayList;
import java.util.List;

/** An N x N grid of cells; the board creates every cell itself (composition). */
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

    public Cell getCell(int row, int col) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            throw new IllegalArgumentException("(" + row + ", " + col + ") is outside the " + size + "x" + size + " board");
        }
        return cells.get(row).get(col);
    }

    public int getSize() {
        return size;
    }

    public List<List<Cell>> getCells() {
        return cells;
    }
}
