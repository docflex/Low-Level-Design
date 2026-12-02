package com.scaler.LLD.Module_3.Class_2.homework;

import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Game;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Symbol;
import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning.ColumnWinningStrategy;
import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning.DiagonalWinningStrategy;
import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning.RowWinningStrategy;

import java.util.List;

import static com.scaler.LLD.Module_3.Class_2.tictactoe.factories.PlayerFactory.createHuman;

/**
 * Homework: review the Game class from the AI activity. Each section makes one problem happen in
 * BuggyGame, then shows what the class-diagram design does instead.
 */
public class CodeReviewDemo {
    private static final Symbol X = new Symbol("X", "Cross");
    private static final Symbol O = new Symbol("O", "Nought");

    public static void main(String[] args) {
        System.out.println("=== 1. A move on a taken cell silently overwrites it ===");
        BuggyGame buggy = newBuggyGame("X", "O");
        buggy.makeMove("Alice", 0, 0);
        buggy.makeMove("Bob", 0, 0);
        System.out.println("    fixed design: " + attempt(() -> {
            Game game = newGame();
            game.makeMove(0, 0);
            game.makeMove(0, 0);
        }));

        System.out.println("\n=== 2. Nothing checks whose turn it is ===");
        buggy = newBuggyGame("X", "O");
        buggy.makeMove("Alice", 0, 0);
        buggy.makeMove("Alice", 1, 1);
        System.out.println("    Alice moved twice in a row");
        System.out.println("    fixed design: makeMove(row, col) has no player parameter -- the game knows whose turn it is");

        System.out.println("\n=== 3. A name that isn't in the game crashes the lookup ===");
        BuggyGame lookup = newBuggyGame("X", "O");
        System.out.println("    " + attempt(() -> lookup.makeMove("Carol", 0, 0)));
        System.out.println("    fixed design: players are objects the game holds; nothing is looked up by name");

        System.out.println("\n=== 4. Off the board: a raw array exception ===");
        BuggyGame offBoard = newBuggyGame("X", "O");
        System.out.println("    " + attempt(() -> offBoard.makeMove("Alice", 3, 3)));
        System.out.println("    fixed design: " + attempt(() -> newGame().makeMove(3, 3)));

        System.out.println("\n=== 5. The game goes on after a win, and nobody can ask who won ===");
        buggy = newBuggyGame("X", "O");
        for (int[] move : new int[][]{{0, 0}, {1, 1}, {0, 1}, {2, 2}, {0, 2}}) {
            buggy.makeMove(move[0] == 0 ? "Alice" : "Bob", move[0], move[1]);
        }
        buggy.makeMove("Bob", 2, 0);
        System.out.println("    Bob was still allowed to move after Alice won");
        Game won = newGame();
        for (int[] move : new int[][]{{0, 0}, {1, 1}, {0, 1}, {2, 2}, {0, 2}}) {
            won.makeMove(move[0], move[1]);
        }
        System.out.println("    fixed design: getWinner() = " + won.getWinner() + "; Bob's next move -> "
                + attempt(() -> won.makeMove(2, 0)));

        System.out.println("\n=== 6. Same symbol for both players: the wrong winner is announced ===");
        buggy = newBuggyGame("X", "X");
        buggy.makeMove("Alice", 0, 0);
        buggy.makeMove("Bob", 0, 1);
        buggy.makeMove("Alice", 0, 2);
        System.out.println("    the row holds marks from BOTH players, yet \"Alice wins!\"");
        System.out.println("    fixed design: " + attempt(() -> Game.builder().size(3)
                .addPlayer(createHuman("Alice", X)).addPlayer(createHuman("Bob", X))
                .addWinningStrategy(new RowWinningStrategy()).build()));

        System.out.println("\n=== 7. A full board with no winner: no draw is ever detected ===");
        buggy = newBuggyGame("X", "O");
        String[] turns = {"Alice", "Bob"};
        int turn = 0;
        for (int[] move : new int[][]{{0, 0}, {0, 1}, {0, 2}, {1, 1}, {1, 0}, {1, 2}, {2, 1}, {2, 0}, {2, 2}}) {
            buggy.makeMove(turns[turn++ % 2], move[0], move[1]);
        }
        System.out.println("    the board is full and the game has no idea it's over");
        Game draw = newGame();
        for (int[] move : new int[][]{{0, 0}, {0, 1}, {0, 2}, {1, 1}, {1, 0}, {1, 2}, {2, 1}, {2, 0}, {2, 2}}) {
            draw.makeMove(move[0], move[1]);
        }
        System.out.println("    fixed design: gameState = " + draw.getGameState());

        System.out.println("\n=== 8. Problems you can't see in a run, only in the code ===");
        System.out.println("    - win rules hard-coded in makeMove(): a new rule (2x2 block) means editing Game;");
        System.out.println("      fixed: add a WinningStrategy class, Game unchanged (GameRulesDemo section 5)");
        System.out.println("    - boolean isBotGame: which player is the bot? what difficulty? fixed: BotPlayer + strategy");
        System.out.println("    - printBoard() inside makeMove(): game logic tied to the console; fixed: BoardView");
        System.out.println("    - String[][] and parallel name/symbol lists: no Cell, Player or Symbol types;");
        System.out.println("      fixed: Board ◆── Cell, Player, Symbol classes");
        System.out.println("    - no move history, so no undo; fixed: moves + snapshots");
    }

    private static BuggyGame newBuggyGame(String aliceSymbol, String bobSymbol) {
        BuggyGame game = new BuggyGame();
        game.boardSize = 3;
        game.board = new String[3][3];
        game.playerNames = List.of("Alice", "Bob");
        game.playerSymbols = List.of(aliceSymbol, bobSymbol);
        game.isBotGame = false;
        return game;
    }

    private static Game newGame() {
        return Game.builder().size(3)
                .addPlayer(createHuman("Alice", X)).addPlayer(createHuman("Bob", O))
                .addWinningStrategy(new RowWinningStrategy())
                .addWinningStrategy(new ColumnWinningStrategy())
                .addWinningStrategy(new DiagonalWinningStrategy())
                .build();
    }

    private static String attempt(Runnable action) {
        try {
            action.run();
            return "accepted";
        } catch (RuntimeException e) {
            return e.getClass().getSimpleName() + ": " + e.getMessage();
        }
    }
}
