package com.scaler.LLD.Module_3.Class_3;

import com.scaler.LLD.Module_3.Class_3.controller.GameController;
import com.scaler.LLD.Module_3.Class_3.model.Board;
import com.scaler.LLD.Module_3.Class_3.model.Game;
import com.scaler.LLD.Module_3.Class_3.model.Move;
import com.scaler.LLD.Module_3.Class_3.model.Symbol;
import com.scaler.LLD.Module_3.Class_3.model.player.BotPlayer;
import com.scaler.LLD.Module_3.Class_3.model.player.HumanPlayer;
import com.scaler.LLD.Module_3.Class_3.model.player.Player;
import com.scaler.LLD.Module_3.Class_3.strategy.RowWinningStrategy;
import com.scaler.LLD.Module_3.Class_3.strategy.WinningStrategy;

import java.util.List;
import java.util.function.Supplier;

/**
 * The client only calls the controller: it never needs to know about Game.getBuilder().
 *  1. Start a game
 *  2. The builder's validations
 *  3. RowWinningStrategy's count maps, fed by hand (making moves comes next class)
 */
public class Client {
    public static void main(String[] args) {
        List<Player> players = List.of(
                new HumanPlayer("Rehber", 123,
                        new Symbol('X', "Cross")),
                new HumanPlayer("Varun", 456,
                        new Symbol('O', "Naught"))
        );

        int boardSize = 3;

        List<WinningStrategy> winningStrategies = List.of(new RowWinningStrategy(boardSize));

        GameController gameController = new GameController();

        System.out.println("=== 1. Start a game through the controller ===");
        Game game = gameController.startGame(boardSize, players, winningStrategies);
        System.out.println("  " + game.getBoard().getSize() + "x" + game.getBoard().getSize() + " board, players "
                + game.getPlayers() + ", state " + game.getGameState()
                + ", first to move: " + game.getPlayers().get(game.getCurrentPlayer()));

        System.out.println("\n=== 2. The builder refuses invalid games ===");
        tryStart("2x2 board", () -> gameController.startGame(2, players, winningStrategies));
        tryStart("3 players on 3x3", () -> gameController.startGame(3, List.of(players.get(0), players.get(1),
                new HumanPlayer("Aman", 789, new Symbol('T', "Triangle"))), winningStrategies));
        tryStart("no winning rule", () -> gameController.startGame(3, players, List.of()));
        tryStart("same symbol twice", () -> gameController.startGame(3, List.of(players.get(0),
                new HumanPlayer("Aman", 789, new Symbol('X', "Cross"))), winningStrategies));
        tryStart("two bots", () -> gameController.startGame(4, List.of(players.get(0),
                new BotPlayer("Bot-1", 1, new Symbol('B', "Bee")), new BotPlayer("Bot-2", 2, new Symbol('C', "Sea"))),
                List.of(new RowWinningStrategy(4))));

        System.out.println("\n=== 3. RowWinningStrategy: one count map per row, O(1) per move ===");
        RowWinningStrategy rows = new RowWinningStrategy(boardSize);
        Board board = game.getBoard();
        int[][] cells = {{0, 0}, {1, 1}, {0, 1}, {2, 2}, {0, 2}};
        for (int i = 0; i < cells.length; i++) {
            Player player = players.get(i % 2);
            Move move = new Move(board.getCell(cells[i][0], cells[i][1]), player);
            System.out.printf("  %-8s at (%d, %d) -> wins by row? %s%n",
                    player, cells[i][0], cells[i][1], rows.checkWinner(move, board));
        }
        System.out.println("  the 5th move made row 0's count for Rehber reach 3 = N");
    }

    private static void tryStart(String label, Supplier<Game> start) {
        try {
            start.get();
            System.out.printf("  %-18s -> started%n", label);
        } catch (IllegalArgumentException e) {
            System.out.printf("  %-18s -> refused: %s%n", label, e.getMessage());
        }
    }
}
