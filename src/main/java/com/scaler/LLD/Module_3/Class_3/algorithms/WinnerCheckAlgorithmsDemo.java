package com.scaler.LLD.Module_3.Class_3.algorithms;

import java.util.HashMap;
import java.util.Map;

/**
 * The four ways to check for a winner after a move, from O(N^3) down to O(1):
 *  1. Every player, every line                      O(N^3)
 *  2. Only the player who just moved, every line    O(N^2)
 *  3. Only the lines through the move               O(N)
 *  4. Count maps: per line, how many symbols each player has there   O(1)
 * Each counts the cells (or counters) it touches, so the costs can be compared.
 */
public class WinnerCheckAlgorithmsDemo {
    private static long work;

    // ---------- 1 and 2: scan every line ----------
    static boolean wins(char[][] b, char p) {
        int n = b.length;
        for (int i = 0; i < n; i++) {
            if (line(b, p, i, 0, 0, 1) || line(b, p, 0, i, 1, 0)) {
                return true;
            }
        }
        return line(b, p, 0, 0, 1, 1) || line(b, p, 0, n - 1, 1, -1);
    }

    /**
     * Reads one whole line starting at (r, c) in direction (dr, dc). It always reads all N cells,
     * so `work` counts the worst case (a real scan could stop at the first mismatch).
     */
    static boolean line(char[][] b, char p, int r, int c, int dr, int dc) {
        boolean all = true;
        for (int k = 0; k < b.length; k++) {
            work++;
            all &= b[r + k * dr][c + k * dc] == p;
        }
        return all;
    }

    static Character algo1(char[][] b, char[] players) {
        for (char p : players) {
            if (wins(b, p)) {
                return p;
            }
        }
        return null;
    }

    static boolean algo2(char[][] b, char mover) {
        return wins(b, mover);
    }

    // ---------- 3: only the lines through the move ----------
    static boolean algo3(char[][] b, int r, int c, boolean checkAntiDiagonal) {
        int n = b.length;
        char p = b[r][c];
        boolean won = line(b, p, r, 0, 0, 1) || line(b, p, 0, c, 1, 0);
        if (!won && r == c) {
            won = line(b, p, 0, 0, 1, 1);
        }
        if (!won && checkAntiDiagonal && r + c == n - 1) {
            won = line(b, p, 0, n - 1, 1, -1);
        }
        return won;
    }

    // ---------- 4: running counts per line ----------
    static class CountMaps {
        final int n;
        final Map<Character, Integer>[] rows, cols;
        final Map<Character, Integer> diag = new HashMap<>(), anti = new HashMap<>();

        @SuppressWarnings("unchecked")
        CountMaps(int n) {
            this.n = n;
            rows = new Map[n];
            cols = new Map[n];
            for (int i = 0; i < n; i++) {
                rows[i] = new HashMap<>();
                cols[i] = new HashMap<>();
            }
        }

        boolean record(int r, int c, char p) {
            boolean won = bump(rows[r], p) | bump(cols[c], p);
            if (r == c) {
                won |= bump(diag, p);
            }
            if (r + c == n - 1) {
                won |= bump(anti, p);
            }
            return won;
        }

        boolean bump(Map<Character, Integer> counts, char p) {
            work++;
            return counts.merge(p, 1, Integer::sum) == n;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. One game, four algorithms: X wins on the anti-diagonal ===");
        int[][] game = {{0, 2}, {0, 0}, {1, 1}, {0, 1}, {2, 0}};
        char[][] b = new char[3][3];
        CountMaps maps = new CountMaps(3);
        for (int i = 0; i < game.length; i++) {
            int r = game[i][0], c = game[i][1];
            char p = i % 2 == 0 ? 'X' : 'O';
            b[r][c] = p;
            boolean counts = maps.record(r, c, p);
            System.out.printf("  move %d: %c at (%d, %d) -> algo1 %-4s algo2 %-5b algo3 %-5b algo3 (i == j only) %-5b algo4 %b%n",
                    i + 1, p, r, c, algo1(b, new char[]{'X', 'O'}), algo2(b, p), algo3(b, r, c, true),
                    algo3(b, r, c, false), counts);
        }
        System.out.println("  checking diagonals only when i == j misses this win: (2, 0) is on the anti-diagonal (2 + 0 == N - 1)");

        System.out.println("\n=== 2. Worst-case work for ONE winner check (N - 1 players, move in the centre) ===");
        System.out.printf("  %-6s %-22s %-21s %-21s %s%n", "N", "1. all players/lines", "2. mover, all lines", "3. lines thru move", "4. count maps");
        for (int n : new int[]{3, 5, 9, 15}) {
            char[][] board = new char[n][n];
            char[] players = new char[n - 1];
            for (int k = 0; k < n - 1; k++) {
                players[k] = (char) ('A' + k);
            }
            int mid = n / 2;
            board[mid][mid] = players[0];
            long[] w = new long[4];
            work = 0; algo1(board, players); w[0] = work;
            work = 0; algo2(board, players[0]); w[1] = work;
            work = 0; algo3(board, mid, mid, true); w[2] = work;
            work = 0; new CountMaps(n).record(mid, mid, players[0]); w[3] = work;
            System.out.printf("  %-6s %-22s %-21s %-21s %s%n", n + "x" + n, w[0] + " cells", w[1] + " cells", w[2] + " cells",
                    w[3] + " updates");
        }
        System.out.println("  grows like N^3, N^2, N and constant: (N-1)(2N+2)N, (2N+2)N, 4N and 4");
        System.out.println("  (algorithm 3 stops early in real code; here it reads all 4 lines of the centre cell)");

        System.out.println("\n=== 3. A move at (2, 2) on a 5x5 board: which lines can it complete? ===");
        int n = 5, r = 2, c = 2;
        System.out.println("  row " + r + ", column " + c
                + (r == c ? ", the main diagonal (2 == 2)" : "")
                + (r + c == n - 1 ? ", the anti-diagonal (2 + 2 == 4 == N - 1)" : ""));
    }
}
