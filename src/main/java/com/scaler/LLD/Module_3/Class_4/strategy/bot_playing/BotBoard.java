package com.scaler.LLD.Module_3.Class_4.strategy.bot_playing;

import com.scaler.LLD.Module_3.Class_4.model.Board;
import com.scaler.LLD.Module_3.Class_4.model.Cell;
import com.scaler.LLD.Module_3.Class_4.model.enums.CellState;
import com.scaler.LLD.Module_3.Class_4.model.player.Player;

import java.util.ArrayList;
import java.util.List;

/**
 * A copy of the board as numbers, for bots to try moves on: EMPTY, ME (the bot), OPPONENT (anyone
 * else). Bots never try moves on the real board, and never use the game's WinningStrategy objects:
 * those keep counts and would record the imaginary moves.
 */
final class BotBoard {
    static final int EMPTY = 0, ME = 1, OPPONENT = 2;

    final int n;
    final int[][] grid;

    private BotBoard(int n) {
        this.n = n;
        this.grid = new int[n][n];
    }

    static BotBoard of(Board board, Player bot) {
        BotBoard copy = new BotBoard(board.getSize());
        for (List<Cell> row : board.getCells()) {
            for (Cell cell : row) {
                if (cell.getCellState() == CellState.FILLED) {
                    copy.grid[cell.getRow()][cell.getCol()] = cell.getPlayer() == bot ? ME : OPPONENT;
                }
            }
        }
        return copy;
    }

    List<int[]> emptyCells() {
        List<int[]> empty = new ArrayList<>();
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == EMPTY) {
                    empty.add(new int[]{r, c});
                }
            }
        }
        return empty;
    }

    /** Does the mark at (r, c) complete its row, its column, or a diagonal it is on? O(N). */
    boolean wins(int r, int c) {
        int mark = grid[r][c];
        boolean row = true, col = true, main = r == c, anti = r + c == n - 1;
        for (int k = 0; k < n; k++) {
            row &= grid[r][k] == mark;
            col &= grid[k][c] == mark;
            main &= grid[k][k] == mark;
            anti &= grid[k][n - 1 - k] == mark;
        }
        return row || col || main || anti;
    }

    /** The first empty cell where `mark` would complete a line, or null. */
    int[] winningCell(int mark) {
        for (int[] cell : emptyCells()) {
            grid[cell[0]][cell[1]] = mark;
            boolean won = wins(cell[0], cell[1]);
            grid[cell[0]][cell[1]] = EMPTY;
            if (won) {
                return cell;
            }
        }
        return null;
    }
}
