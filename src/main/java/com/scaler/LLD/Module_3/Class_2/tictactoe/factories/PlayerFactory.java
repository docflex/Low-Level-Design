package com.scaler.LLD.Module_3.Class_2.tictactoe.factories;

import com.scaler.LLD.Module_3.Class_2.tictactoe.models.BotDifficultyLevel;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.BotPlayer;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.HumanPlayer;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Player;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Symbol;

/** Creates players, so clients never need to know the concrete Player classes. */
public class PlayerFactory {
    private PlayerFactory() {
    }

    public static Player createHuman(String name, Symbol symbol) {
        return new HumanPlayer(name, symbol);
    }

    public static Player createBot(String name, Symbol symbol, BotDifficultyLevel level) {
        return new BotPlayer(name, symbol, level);
    }
}
