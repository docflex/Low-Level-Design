package com.scaler.LLD.Module_3.Class_3.model.player;

import com.scaler.LLD.Module_3.Class_3.model.Symbol;
import com.scaler.LLD.Module_3.Class_3.model.enums.PlayerType;

/** Abstract: every player is a HumanPlayer or a BotPlayer, and each sets its own PlayerType. */
public abstract class Player {
    private final String name;
    private final int playerId;
    private final Symbol symbol;
    private final PlayerType type;

    protected Player(String name, int playerId, Symbol symbol, PlayerType type) {
        this.name = name;
        this.playerId = playerId;
        this.symbol = symbol;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public int getPlayerId() {
        return playerId;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public PlayerType getType() {
        return type;
    }

    @Override
    public String toString() {
        return name + " (" + symbol + ")";
    }
}
