package com.scaler.LLD.Module_3.Class_4;

import com.scaler.LLD.Module_3.Class_4.controller.GameController;
import com.scaler.LLD.Module_3.Class_4.model.Game;
import com.scaler.LLD.Module_3.Class_4.model.Symbol;
import com.scaler.LLD.Module_3.Class_4.model.enums.BotPlayingStrategyLevel;
import com.scaler.LLD.Module_3.Class_4.model.enums.GameState;
import com.scaler.LLD.Module_3.Class_4.model.player.BotPlayer;
import com.scaler.LLD.Module_3.Class_4.model.player.HumanPlayer;
import com.scaler.LLD.Module_3.Class_4.model.player.Player;
import com.scaler.LLD.Module_3.Class_4.strategy.winning.ColumnWinningStrategy;
import com.scaler.LLD.Module_3.Class_4.strategy.winning.DiagonalWinningStrategy;
import com.scaler.LLD.Module_3.Class_4.strategy.winning.RowWinningStrategy;
import com.scaler.LLD.Module_3.Class_4.strategy.winning.WinningStrategy;

import java.util.List;
import java.util.Scanner;

/**
 * Human vs bot, through the controller, with the game loop from class. Rehber's moves are read from a
 * Scanner over a string ("row col row col ..."), so the demo runs without anyone typing; to play
 * yourself, create the HumanPlayer with the 3-argument constructor (it reads the keyboard).
 */
public class Client {
    public static void main(String[] args) {
        System.out.println("=== 1. Rehber vs an EASY bot -- including a taken cell and a cell off the board ===");
        play("1 1   1 1   5 5   0 1   2 1", BotPlayingStrategyLevel.EASY);

        System.out.println("\n=== 2. Rehber vs a MEDIUM bot -- it blocks one threat, but not two at once ===");
        play("0 0   1 1   1 0   2 0", BotPlayingStrategyLevel.MEDIUM);

        System.out.println("\n=== 3. Rehber vs a HARD bot -- minimax never loses ===");
        play("1 1   0 2   1 0   0 1   2 2", BotPlayingStrategyLevel.HARD);
    }

    private static void play(String rehbersMoves, BotPlayingStrategyLevel level) {
        List<Player> players = List.of(
                new HumanPlayer("Rehber", 123,
                        new Symbol('X', "Cross"), new Scanner(rehbersMoves)),
                new BotPlayer("Bot", 456,
                        new Symbol('O', "Naught"), level)
        );

        int boardSize = 3;

        List<WinningStrategy> winningStrategies = List.of(new RowWinningStrategy(boardSize),
                new ColumnWinningStrategy(boardSize), new DiagonalWinningStrategy(boardSize));

        GameController gameController = new GameController();
        Game game = gameController.startGame(boardSize, players, winningStrategies);

        while (gameController.getGameState(game).equals(GameState.IN_PROGRESS)) {
            gameController.printBoard(game);
            gameController.makeMove(game);
        }
        gameController.printBoard(game);

        if (gameController.getGameState(game).equals(GameState.DRAW)) {
            System.out.println("The Game is a DRAW");
        } else {
            Player player = gameController.getWinner(game);
            System.out.println(player.getName() + " Has WON!!");
        }
        System.out.println("(" + game.getMoves().size() + " moves recorded)");
    }
}
