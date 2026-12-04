package com.scaler.LLD.Module_3.Class_3.controller;

import com.scaler.LLD.Module_3.Class_3.model.Game;
import com.scaler.LLD.Module_3.Class_3.model.player.Player;
import com.scaler.LLD.Module_3.Class_3.strategy.WinningStrategy;

import java.util.List;

/**
 * The API the outside world calls. Clients (a frontend, or here main()) never touch Game's builder
 * directly; in a Spring app this method would be exposed as a POST endpoint.
 */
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
}
