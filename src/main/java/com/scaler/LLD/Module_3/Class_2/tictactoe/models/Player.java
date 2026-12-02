package com.scaler.LLD.Module_3.Class_2.tictactoe.models;

/**
 * Abstract: every player is either a human or a bot. Game ◇── Player: players are created outside
 * the game (PlayerFactory) and passed in, so they exist independently of any one game.
 */
public abstract class Player {
    private final String name;
    private final Symbol symbol;
    private final PlayerType playerType;

    protected Player(String name, Symbol symbol, PlayerType playerType) {
        this.name = name;
        this.symbol = symbol;
        this.playerType = playerType;
    }

    public String getName() {
        return name;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public PlayerType getPlayerType() {
        return playerType;
    }

    @Override
    public String toString() {
        return name + " (" + symbol + ")";
    }
}
