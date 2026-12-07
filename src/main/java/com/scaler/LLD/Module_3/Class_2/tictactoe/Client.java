package com.scaler.LLD.Module_3.Class_2.tictactoe;

import com.scaler.LLD.Module_3.Class_2.tictactoe.controllers.GameController;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.BotDifficultyLevel;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.BotPlayer;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.CellState;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Game;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.GameState;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Move;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Symbol;
import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning.WinningStrategyType;

import java.util.List;

import static com.scaler.LLD.Module_3.Class_2.tictactoe.factories.PlayerFactory.createBot;
import static com.scaler.LLD.Module_3.Class_2.tictactoe.factories.PlayerFactory.createHuman;

/**
 * Tic Tac Toe driven from a hard-coded main() (the interaction mode agreed for this problem; nothing
 * is persisted). The client only talks to the controller.
 */
public class Client {
    private static final GameController controller = new GameController();
    private static final List<WinningStrategyType> CLASSIC =
            List.of(WinningStrategyType.ROW, WinningStrategyType.COLUMN, WinningStrategyType.DIAGONAL);
    private static final Symbol X = new Symbol("X", "Cross");
    private static final Symbol O = new Symbol("O", "Nought");

    public static void main(String[] args) {
        System.out.println("=== 1. Human vs human on a 3x3 board ===");
        Game game = controller.startGame(3, List.of(createHuman("Alice", X), createHuman("Bob", O)), CLASSIC);
        for (int[] cell : new int[][]{{0, 0}, {1, 1}, {0, 1}, {2, 2}, {0, 2}}) {
            System.out.println("  " + controller.makeMove(game, cell[0], cell[1]));
        }
        printResult(game);

        System.out.println("\n=== 2. Global undo: anyone can undo the last move ===");
        game = controller.startGame(3, List.of(createHuman("Alice", X), createHuman("Bob", O)), CLASSIC);
        controller.makeMove(game, 0, 0);
        controller.makeMove(game, 1, 1);
        controller.makeMove(game, 2, 2);
        System.out.print(controller.display(game));
        System.out.println("  Bob presses undo -> removed " + controller.undo(game)
                + "; it's " + game.getCurrentPlayer().getName() + "'s turn again");
        System.out.print(controller.display(game));
        System.out.println("  " + controller.makeMove(game, 0, 2));

        List<int[]> alicePlan = List.of(new int[]{1, 1}, new int[]{0, 2}, new int[]{2, 0}, new int[]{0, 0},
                new int[]{2, 2}, new int[]{1, 0}, new int[]{0, 1}, new int[]{1, 2}, new int[]{2, 1});

        System.out.println("\n=== 3. Alice vs an EASY bot (it just takes the first empty cell) ===");
        playAgainstBot(BotDifficultyLevel.EASY, alicePlan);

        System.out.println("\n=== 4. The same plan vs a HARD bot (it blocks, then wins) ===");
        playAgainstBot(BotDifficultyLevel.HARD, alicePlan);
    }

    /** Alice plays the first cell of her plan that's still free; the bot decides for itself. */
    private static void playAgainstBot(BotDifficultyLevel level, List<int[]> plan) {
        Game game = controller.startGame(3, List.of(createHuman("Alice", X), createBot("Bot", O, level)), CLASSIC);
        while (controller.getGameState(game) == GameState.IN_PROGRESS) {
            Move move;
            if (game.getCurrentPlayer() instanceof BotPlayer) {
                move = controller.makeBotMove(game);
            } else {
                int[] cell = plan.stream()
                        .filter(c -> game.getBoard().getCell(c[0], c[1]).getCellState() == CellState.EMPTY)
                        .findFirst().orElseThrow();
                move = controller.makeMove(game, cell[0], cell[1]);
            }
            System.out.println("  " + move);
        }
        printResult(game);
    }

    private static void printResult(Game game) {
        System.out.print(controller.display(game));
        System.out.println("  Result: " + (controller.getGameState(game) == GameState.WON
                ? "WON by " + controller.getWinner(game) : controller.getGameState(game)));
    }
}
