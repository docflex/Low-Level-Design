package com.scaler.LLD.Module_3.Class_4.minimax;

import com.scaler.LLD.Module_3.Class_4.model.Board;
import com.scaler.LLD.Module_3.Class_4.model.Cell;
import com.scaler.LLD.Module_3.Class_4.model.Move;
import com.scaler.LLD.Module_3.Class_4.model.Symbol;
import com.scaler.LLD.Module_3.Class_4.model.enums.BotPlayingStrategyLevel;
import com.scaler.LLD.Module_3.Class_4.model.enums.CellState;
import com.scaler.LLD.Module_3.Class_4.model.player.BotPlayer;
import com.scaler.LLD.Module_3.Class_4.model.player.Player;
import com.scaler.LLD.Module_3.Class_4.strategy.bot_playing.HardBot;
import com.scaler.LLD.Module_3.Class_4.strategy.winning.ColumnWinningStrategy;
import com.scaler.LLD.Module_3.Class_4.strategy.winning.DiagonalWinningStrategy;
import com.scaler.LLD.Module_3.Class_4.strategy.winning.RowWinningStrategy;
import com.scaler.LLD.Module_3.Class_4.strategy.winning.WinningStrategy;

import java.io.OutputStream;
import java.io.PrintStream;
import java.util.List;

/**
 * Minimax, explained with real numbers:
 *  1. The opponent is about to win -> blocking is the only move that doesn't lose
 *  2. The bot is closer to winning -> it finds the move that makes two threats at once
 *  3. The hard bot never loses (bot-vs-bot games)
 *  4. Why minimax doesn't scale: positions searched as the board grows
 * Scores are from the bot's side: win = 10 - depth, loss = depth - 10, draw = 0.
 */
public class MinimaxDemo {
    private static final HardBot HARD = new HardBot();

    public static void main(String[] args) {
        BotPlayer bot = new BotPlayer("Bot", 1, new Symbol('O', "Naught"), BotPlayingStrategyLevel.HARD);
        BotPlayer x = new BotPlayer("Rehber", 2, new Symbol('X', "Cross"), BotPlayingStrategyLevel.EASY);

        System.out.println("=== 1. X threatens row 0 -- the bot (O) must block ===");
        explain(board(new String[]{"X X .", ". O .", ". . ."}, bot, x), bot);

        System.out.println("\n=== 2. The bot (O) is closer to winning -- it plays for two threats at once ===");
        explain(board(new String[]{"O X X", "X . O", "O . ."}, bot, x), bot);
        System.out.println("  O at (2, 2) threatens row 2 AND the main diagonal: X can block only one.");

        System.out.println("\n=== 3. Bot vs bot on 3x3 ===");
        for (BotPlayingStrategyLevel[] pair : new BotPlayingStrategyLevel[][]{
                {BotPlayingStrategyLevel.EASY, BotPlayingStrategyLevel.HARD},
                {BotPlayingStrategyLevel.HARD, BotPlayingStrategyLevel.EASY},
                {BotPlayingStrategyLevel.MEDIUM, BotPlayingStrategyLevel.HARD},
                {BotPlayingStrategyLevel.HARD, BotPlayingStrategyLevel.HARD}}) {
            System.out.printf("  %-6s (X, first) vs %-6s (O) -> %s%n", pair[0], pair[1], botGame(pair[0], pair[1]));
        }

        System.out.println("\n=== 4. Why minimax doesn't scale ===");
        long nodes = Counter.count(new int[3][3], 2);
        System.out.printf("  3x3, empty board:           %,12d positions searched%n", nodes);
        int[][] order = {{0, 0}, {0, 1}, {0, 2}, {1, 0}, {1, 1}, {0, 3}, {1, 3}, {1, 2}, {2, 0}, {2, 1}, {3, 0}, {2, 2},
                {3, 1}, {2, 3}, {3, 3}, {3, 2}};
        for (int empty : new int[]{8, 9, 10}) {
            int[][] g = new int[4][4];
            int turn = 2;
            for (int k = 0; k < 16 - empty; k++) {
                g[order[k][0]][order[k][1]] = turn;
                turn = 3 - turn;
            }
            System.out.printf("  4x4, %2d empty cells left:   %,12d positions searched%n", empty, Counter.count(g, turn));
        }
        System.out.println("  each extra empty cell multiplies the work about 10x -- a whole 4x4 game is out of reach,");
        System.out.println("  which is why HardBot only searches fully when 9 or fewer cells are empty.");
    }

    private static void explain(Board board, Player bot) {
        int[][] scores = HARD.scoreEveryMove(board, bot);
        Move choice = HARD.makeMove(board, bot);
        for (int r = 0; r < board.getSize(); r++) {
            StringBuilder marks = new StringBuilder("    ");
            StringBuilder values = new StringBuilder("      scores:  ");
            for (int c = 0; c < board.getSize(); c++) {
                Cell cell = board.getCells().get(r).get(c);
                marks.append(cell.getCellState() == CellState.FILLED ? cell.getPlayer().getSymbol().getCharacter() : '.').append(' ');
                values.append(scores[r][c] == Integer.MIN_VALUE ? "  ." : String.format("%3d", scores[r][c])).append(' ');
            }
            System.out.println(marks + "   " + values);
        }
        System.out.println("  HardBot plays (" + choice.getCell().getRow() + ", " + choice.getCell().getCol() + ")");
    }

    private static Board board(String[] rows, Player o, Player x) {
        Board board = new Board(rows.length);
        for (int r = 0; r < rows.length; r++) {
            String[] marks = rows[r].split(" ");
            for (int c = 0; c < marks.length; c++) {
                if (!marks[c].equals(".")) {
                    board.updateBoard(new Move(new Cell(r, c), marks[c].equals("O") ? o : x));
                }
            }
        }
        return board;
    }

    /** Two bots play on a plain board with the three winning strategies (the Game allows only one bot). */
    private static String botGame(BotPlayingStrategyLevel first, BotPlayingStrategyLevel second) {
        List<Player> bots = List.of(new BotPlayer("X-" + first, 1, new Symbol('X', "Cross"), first),
                new BotPlayer("O-" + second, 2, new Symbol('O', "Naught"), second));
        Board board = new Board(3);
        List<WinningStrategy> rules = List.of(new RowWinningStrategy(3), new ColumnWinningStrategy(3), new DiagonalWinningStrategy(3));
        PrintStream out = System.out;
        System.setOut(new PrintStream(OutputStream.nullOutputStream()));
        try {
            for (int turn = 0; turn < 9; turn++) {
                Player player = bots.get(turn % 2);
                Move move = player.makeMove(board);
                board.updateBoard(move);
                boolean won = false;
                for (WinningStrategy rule : rules) {
                    won = rule.checkWinner(move, board) | won;
                }
                if (won) {
                    return player.getName() + " wins";
                }
            }
            return "draw";
        } finally {
            System.setOut(out);
        }
    }

    /** Counts the positions a plain minimax visits (same rules as HardBot's search). */
    private static final class Counter {
        static long nodes;

        static long count(int[][] g, int turn) {
            nodes = 0;
            search(g, turn, -1, -1);
            return nodes;
        }

        static void search(int[][] g, int turn, int lr, int lc) {
            nodes++;
            int n = g.length;
            if (lr >= 0) {
                int p = g[lr][lc];
                boolean row = true, col = true, main = lr == lc, anti = lr + lc == n - 1;
                for (int k = 0; k < n; k++) {
                    row &= g[lr][k] == p;
                    col &= g[k][lc] == p;
                    main &= g[k][k] == p;
                    anti &= g[k][n - 1 - k] == p;
                }
                if (row || col || main || anti) {
                    return;
                }
            }
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < n; c++) {
                    if (g[r][c] == 0) {
                        g[r][c] = turn;
                        search(g, 3 - turn, r, c);
                        g[r][c] = 0;
                    }
                }
            }
        }
    }
}
