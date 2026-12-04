package com.scaler.LLD.Module_3.Class_4.strategy.winning;

import com.scaler.LLD.Module_3.Class_4.model.Board;
import com.scaler.LLD.Module_3.Class_4.model.Move;

/** Returns true if this move wins under this rule. Called once for every move. */
public interface WinningStrategy {
    boolean checkWinner(Move move, Board board);
}
