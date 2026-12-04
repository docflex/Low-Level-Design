package com.scaler.LLD.Module_3.Class_4.model.player;

import com.scaler.LLD.Module_3.Class_4.model.Board;
import com.scaler.LLD.Module_3.Class_4.model.Move;
import com.scaler.LLD.Module_3.Class_4.model.Symbol;
import com.scaler.LLD.Module_3.Class_4.model.enums.PlayerType;

/** Each kind of player decides its moves differently, so makeMove() belongs to Player. */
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

    public abstract Move makeMove(Board board);

    @Override
    public String toString() {
        return name + " (" + symbol + ")";
    }
}
