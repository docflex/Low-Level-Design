package com.scaler.LLD.Module_3.Class_2.tictactoe.models;

/** One square of the board. Board ◆── Cell: cells are created by the board and live and die with it. */
public class Cell {
    private final int row;
    private final int col;
    private CellState cellState;
    private Symbol symbol;

    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        this.cellState = CellState.EMPTY;
    }

    public void fill(Symbol symbol) {
        this.symbol = symbol;
        this.cellState = CellState.FILLED;
    }

    /** Used by move-based undo: puts the cell back to empty. */
    public void clear() {
        this.symbol = null;
        this.cellState = CellState.EMPTY;
    }

    public void block() {
        this.symbol = null;
        this.cellState = CellState.BLOCKED;
    }

    public boolean has(Symbol other) {
        return cellState == CellState.FILLED && symbol.equals(other);
    }

    Cell copy() {
        Cell copy = new Cell(row, col);
        copy.cellState = cellState;
        copy.symbol = symbol;
        return copy;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public CellState getCellState() {
        return cellState;
    }

    public Symbol getSymbol() {
        return symbol;
    }
}
