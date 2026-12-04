package com.scaler.LLD.Module_3.Class_4.controller;

import com.scaler.LLD.Module_3.Class_4.model.Board;
import com.scaler.LLD.Module_3.Class_4.model.Game;
import com.scaler.LLD.Module_3.Class_4.model.enums.GameState;
import com.scaler.LLD.Module_3.Class_4.model.player.Player;
import com.scaler.LLD.Module_3.Class_4.strategy.winning.WinningStrategy;

import java.util.List;

public class GameController {
    public Game startGame(int boardSize,
                          List<Player> players,
                          List<WinningStrategy> winningStrategies) {
        return Game.getBuilder()
                .setBoardSize(boardSize)
                .setPlayers(players)
                .setWinningStrategies(winningStrategies)
                .build();
    }

    public GameState getGameState(Game game) {
        return game.getGameState();
    }

    public void printBoard(Game game) {
        Board board = game.getBoard();
        board.printBoard();
    }

    public void makeMove(Game game) {
        game.makeMove();
    }

    public Player getWinner(Game game) {
        return game.getWinner();
    }
}
