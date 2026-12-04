package com.scaler.LLD.Module_3.Class_3.model.player;

import com.scaler.LLD.Module_3.Class_3.model.Symbol;
import com.scaler.LLD.Module_3.Class_3.model.enums.PlayerType;

public class BotPlayer extends Player {
    public BotPlayer(String name, int playerId, Symbol symbol) {
        super(name, playerId, symbol, PlayerType.BOT);
    }
}
