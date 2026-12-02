package com.scaler.LLD.Module_3.Class_2.tictactoe.controllers;

import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Game;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.GameState;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Move;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Player;
import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning.WinningStrategyFactory;
import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning.WinningStrategyType;
import com.scaler.LLD.Module_3.Class_2.tictactoe.views.BoardView;

import java.util.List;

/**
 * The C in MVC: the entry point the client (here, main()) talks to. It turns requests into calls on
 * the model and hands back what the view needs. Nothing is persisted, so there is no repository
 * layer; the game rules live in the model (Game) and its strategies.
 */
public class GameController {

    public Game startGame(int size, List<Player> players, List<WinningStrategyType> rules) {
        Game.GameBuilder builder = Game.builder().size(size);
        players.forEach(builder::addPlayer);
        rules.forEach(rule -> builder.addWinningStrategy(WinningStrategyFactory.get(rule)));
        return builder.build();
    }

    public Move makeMove(Game game, int row, int col) {
        return game.makeMove(row, col);
    }

    public Move makeBotMove(Game game) {
        return game.makeBotMove();
    }

    public Move undo(Game game) {
        return game.undo();
    }

    public GameState getGameState(Game game) {
        return game.getGameState();
    }

    public Player getWinner(Game game) {
        return game.getWinner();
    }

    public String display(Game game) {
        return BoardView.render(game.getBoard());
    }
}
