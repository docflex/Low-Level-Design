package com.scaler.LLD.Module_3.Class_2.tictactoe;

import com.scaler.LLD.Module_3.Class_2.tictactoe.models.BotDifficultyLevel;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.BotPlayer;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Game;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Move;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Player;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Symbol;
import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning.BlockWinningStrategy;
import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning.ColumnWinningStrategy;
import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning.DiagonalWinningStrategy;
import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning.RowWinningStrategy;
import com.scaler.LLD.Module_3.Class_2.tictactoe.views.BoardView;

import java.util.function.Supplier;

import static com.scaler.LLD.Module_3.Class_2.tictactoe.factories.PlayerFactory.createBot;
import static com.scaler.LLD.Module_3.Class_2.tictactoe.factories.PlayerFactory.createHuman;

/**
 * Every rule from the requirements, including the ways a game or a move is refused:
 *  1. GameBuilder refuses invalid set-ups (requirements 2-4)
 *  2. Invalid moves are refused
 *  3. A draw
 *  4. BLOCKED cells -- why CellState is an enum, not boolean isEmpty
 *  5. A new 2x2 winning rule with no change to Game
 *  6. The three bot levels on the same position
 */
public class GameRulesDemo {
    private static final Symbol X = new Symbol("X", "Cross");
    private static final Symbol O = new Symbol("O", "Nought");
    private static final Symbol T = new Symbol("T", "Triangle");

    public static void main(String[] args) {
        Player alice = createHuman("Alice", X);
        Player bob = createHuman("Bob", O);

        System.out.println("=== 1. GameBuilder refuses invalid set-ups ===");
        tryBuild("same symbol twice", () -> classic(3).addPlayer(alice).addPlayer(createHuman("Eve", X)).build());
        tryBuild("3 players on 3x3", () -> classic(3).addPlayer(alice).addPlayer(bob).addPlayer(createHuman("Carl", T)).build());
        tryBuild("two bots", () -> classic(4).addPlayer(createBot("B1", X, BotDifficultyLevel.EASY))
                .addPlayer(createBot("B2", O, BotDifficultyLevel.HARD)).build());
        tryBuild("2x2 board", () -> classic(2).addPlayer(alice).addPlayer(bob).build());
        tryBuild("no winning rule", () -> Game.builder().size(3).addPlayer(alice).addPlayer(bob).build());
        tryBuild("3 players on 4x4", () -> classic(4).addPlayer(alice).addPlayer(bob).addPlayer(createHuman("Carl", T)).build());

        System.out.println("\n=== 2. Invalid moves are refused ===");
        Game game = classic(3).addPlayer(alice).addPlayer(bob).build();
        game.makeMove(0, 0);
        tryMove("Bob on Alice's cell", () -> game.makeMove(0, 0));
        tryMove("off the board", () -> game.makeMove(3, 1));
        tryMove("bot move on a human's turn", game::makeBotMove);
        game.makeMove(1, 1);
        game.makeMove(0, 1);
        game.makeMove(2, 2);
        game.makeMove(0, 2);
        System.out.println("  Alice completes row 0 -> " + game.getGameState() + ", winner " + game.getWinner());
        tryMove("a move after the game is won", () -> game.makeMove(2, 0));

        System.out.println("\n=== 3. A draw ===");
        Game draw = classic(3).addPlayer(alice).addPlayer(bob).build();
        for (int[] cell : new int[][]{{0, 0}, {0, 1}, {0, 2}, {1, 1}, {1, 0}, {1, 2}, {2, 1}, {2, 0}, {2, 2}}) {
            draw.makeMove(cell[0], cell[1]);
        }
        System.out.print(BoardView.render(draw.getBoard()));
        System.out.println("  board full, no line -> " + draw.getGameState());

        System.out.println("\n=== 4. A BLOCKED cell (the third CellState) ===");
        Game blocked = classic(3).addPlayer(alice).addPlayer(bob).blockedCell(1, 1).build();
        tryMove("playing on the blocked centre", () -> blocked.makeMove(1, 1));
        System.out.print(BoardView.render(blocked.getBoard()));

        System.out.println("\n=== 5. A new rule: a 2x2 block wins -- added without touching Game ===");
        Game fourByFour = Game.builder().size(4)
                .addPlayer(alice).addPlayer(bob).addPlayer(createHuman("Carl", T))
                .addWinningStrategy(new RowWinningStrategy())
                .addWinningStrategy(new ColumnWinningStrategy())
                .addWinningStrategy(new DiagonalWinningStrategy())
                .addWinningStrategy(new BlockWinningStrategy())
                .build();
        for (int[] cell : new int[][]{{0, 0}, {3, 3}, {2, 0}, {0, 1}, {3, 2}, {1, 3}, {1, 0}, {2, 2}, {2, 1}, {1, 1}}) {
            fourByFour.makeMove(cell[0], cell[1]);
        }
        System.out.print(BoardView.render(fourByFour.getBoard()));
        System.out.println("  " + fourByFour.getGameState() + " by " + fourByFour.getWinner() + " with a 2x2 block");

        System.out.println("\n=== 6. The three bot levels ===");
        botChoices("Position A: O can win at (1, 2)", alice, new int[][]{{0, 0}, {1, 0}, {2, 2}, {1, 1}, {0, 2}});
        botChoices("Position B: O can't win; X threatens (2, 2)", alice, new int[][]{{2, 0}, {1, 1}, {2, 1}});
    }

    /** Alice (X) and the bot (O) play the given cells in turn; then each bot level picks its move. */
    private static void botChoices(String label, Player alice, int[][] cells) {
        System.out.println("  " + label);
        for (BotDifficultyLevel level : BotDifficultyLevel.values()) {
            Game position = classic(3).addPlayer(alice).addPlayer(createBot("Bot", O, level)).build();
            for (int[] cell : cells) {
                position.makeMove(cell[0], cell[1]);
            }
            if (level == BotDifficultyLevel.EASY) {
                System.out.print(BoardView.render(position.getBoard()).indent(2));
            }
            BotPlayer bot = (BotPlayer) position.getCurrentPlayer();
            Move choice = position.makeBotMove();
            System.out.printf("    %-6s -> (%d, %d)%s%n", bot.getDifficultyLevel(), choice.getRow(), choice.getCol(),
                    position.getWinner() == bot ? "  wins" : "");
        }
    }

    private static Game.GameBuilder classic(int size) {
        return Game.builder().size(size)
                .addWinningStrategy(new RowWinningStrategy())
                .addWinningStrategy(new ColumnWinningStrategy())
                .addWinningStrategy(new DiagonalWinningStrategy());
    }

    private static void tryBuild(String label, Supplier<Game> build) {
        try {
            Game game = build.get();
            System.out.printf("  %-18s -> built (%d players)%n", label, game.getPlayers().size());
        } catch (IllegalArgumentException e) {
            System.out.printf("  %-18s -> refused: %s%n", label, e.getMessage());
        }
    }

    private static void tryMove(String label, Supplier<Move> move) {
        try {
            System.out.printf("  %-30s -> played %s%n", label, move.get());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.printf("  %-30s -> refused: %s%n", label, e.getMessage());
        }
    }
}
