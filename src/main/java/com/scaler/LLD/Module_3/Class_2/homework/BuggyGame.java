package com.scaler.LLD.Module_3.Class_2.homework;

import java.util.List;

/**
 * The Game class from the AI activity, kept as it was (only the empty check methods are filled in,
 * the way their comments describe). Run CodeReviewDemo to see each of its problems happen.
 */
class BuggyGame {
    int boardSize;
    String[][] board;
    List<String> playerNames;
    List<String> playerSymbols;
    boolean isBotGame;

    void makeMove(String playerName, int row, int col) {
        String symbol = getSymbolForPlayer(playerName);
        board[row][col] = symbol;

        if (checkRowWin(row) || checkColWin(col) || checkDiagonalWin()) {
            System.out.println(playerName + " wins!");
        }

        printBoard();
    }

    boolean checkRowWin(int row) {
        String first = board[row][0];
        for (int col = 1; col < boardSize && first != null; col++) {
            if (!first.equals(board[row][col])) {
                return false;
            }
        }
        return first != null;
    }

    boolean checkColWin(int col) {
        String first = board[0][col];
        for (int row = 1; row < boardSize && first != null; row++) {
            if (!first.equals(board[row][col])) {
                return false;
            }
        }
        return first != null;
    }

    boolean checkDiagonalWin() {
        String main = board[0][0];
        String anti = board[0][boardSize - 1];
        boolean mainWins = main != null;
        boolean antiWins = anti != null;
        for (int i = 1; i < boardSize; i++) {
            mainWins &= main != null && main.equals(board[i][i]);
            antiWins &= anti != null && anti.equals(board[i][boardSize - 1 - i]);
        }
        return mainWins || antiWins;
    }

    String getSymbolForPlayer(String playerName) {
        int idx = playerNames.indexOf(playerName);
        return playerSymbols.get(idx);
    }

    void printBoard() {
        StringBuilder line = new StringBuilder("      board:");
        for (String[] row : board) {
            line.append(' ');
            for (String cell : row) {
                line.append(cell == null ? "." : cell);
            }
        }
        System.out.println(line);
    }
}
