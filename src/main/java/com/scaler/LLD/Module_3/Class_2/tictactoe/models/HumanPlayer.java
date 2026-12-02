package com.scaler.LLD.Module_3.Class_2.tictactoe.models;

/** A human's moves come from outside (here: the hard-coded main()). */
public class HumanPlayer extends Player {
    public HumanPlayer(String name, Symbol symbol) {
        super(name, symbol, PlayerType.HUMAN);
    }
}
