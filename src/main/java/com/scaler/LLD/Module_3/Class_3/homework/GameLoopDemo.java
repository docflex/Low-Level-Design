package com.scaler.LLD.Module_3.Class_3.homework;

import com.scaler.LLD.Module_3.Class_3.controller.GameController;
import com.scaler.LLD.Module_3.Class_3.model.Game;
import com.scaler.LLD.Module_3.Class_3.model.Symbol;
import com.scaler.LLD.Module_3.Class_3.model.player.HumanPlayer;
import com.scaler.LLD.Module_3.Class_3.model.player.Player;
import com.scaler.LLD.Module_3.Class_3.strategy.RowWinningStrategy;
import com.scaler.LLD.Module_3.Class_3.strategy.WinningStrategy;

import java.util.Arrays;
import java.util.List;

/**
 * Homework: the game loop and the other two winning strategies, played through to the end:
 *  1. a row win   2. a column win   3. an anti-diagonal win   4. a draw   5. refused moves
 */
public class GameLoopDemo {
    private static final GameController controller = new GameController();

    public static void main(String[] args) {
        System.out.println("=== 1. Row win ===");
        play(3, new int[][]{{0, 0}, {1, 1}, {0, 1}, {2, 2}, {0, 2}});

        System.out.println("\n=== 2. Column win ===");
        play(3, new int[][]{{0, 1}, {0, 0}, {1, 1}, {1, 0}, {2, 2}, {2, 0}});

        System.out.println("\n=== 3. Anti-diagonal win (row + col == N - 1) ===");
        play(3, new int[][]{{0, 2}, {0, 0}, {1, 1}, {0, 1}, {2, 0}});

        System.out.println("\n=== 4. Draw ===");
        play(3, new int[][]{{0, 0}, {0, 1}, {0, 2}, {1, 1}, {1, 0}, {1, 2}, {2, 1}, {2, 0}, {2, 2}});

        System.out.println("\n=== 5. Refused moves: a taken cell and a cell off the board ===");
        play(3, new int[][]{{1, 1}, {1, 1}, {3, 0}, {0, 0}, {2, 2}, {0, 2}, {2, 0}, {0, 1}});
    }

    private static void play(int n, int[][] moves) {
        List<Player> players = List.of(
                new HumanPlayer("Rehber", 123, new Symbol('X', "Cross")),
                new HumanPlayer("Varun", 456, new Symbol('O', "Naught")));
        // a fresh set of strategies per game: they keep counts
        List<WinningStrategy> strategies = List.of(new RowWinningStrategy(n), new ColumnWinningStrategy(n),
                new DiagonalWinningStrategy(n));
        Game game = controller.startGame(n, players, strategies);
        new GameLoop(game).run(Arrays.asList(moves));
    }
}
