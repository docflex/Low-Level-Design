package com.scaler.LLD.Module_3.Class_4.strategy.bot_playing;

import com.scaler.LLD.Module_3.Class_4.model.Board;
import com.scaler.LLD.Module_3.Class_4.model.Cell;
import com.scaler.LLD.Module_3.Class_4.model.Move;
import com.scaler.LLD.Module_3.Class_4.model.enums.CellState;
import com.scaler.LLD.Module_3.Class_4.model.player.Player;

/** Easy: the first unoccupied cell, row by row. */
public class EasyBot implements BotPlayingStrategy {
    @Override
    public Move makeMove(Board board, Player bot) {
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                if (board.getCells().get(i).get(j).getCellState().equals(CellState.EMPTY)) {
                    return new Move(new Cell(i, j), null); // the bot sets itself as the player
                }
            }
        }
        throw new IllegalStateException("No Moves Found");
    }
}
