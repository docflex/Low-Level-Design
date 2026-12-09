package com.scaler.LLD.Module_3.Class_3.homework;

import com.scaler.LLD.Module_3.Class_3.model.Board;
import com.scaler.LLD.Module_3.Class_3.model.Move;
import com.scaler.LLD.Module_3.Class_3.model.player.Player;
import com.scaler.LLD.Module_3.Class_3.strategy.WinningStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Homework solution: RowWinningStrategy's idea, one count map per COLUMN. O(1) per move. */
public class ColumnWinningStrategy implements WinningStrategy {
    private final List<Map<Player, Integer>> lookupTable = new ArrayList<>();
    private final int boardSize;

    public ColumnWinningStrategy(int boardSize) {
        this.boardSize = boardSize;
        for (int i = 0; i < boardSize; i++) {
            lookupTable.add(new HashMap<>());
        }
    }

    @Override
    public boolean checkWinner(Move move, Board board) {
        Map<Player, Integer> colMap = lookupTable.get(move.getCell().getCol());
        int count = colMap.merge(move.getPlayer(), 1, Integer::sum);
        return count == boardSize;
    }
}
