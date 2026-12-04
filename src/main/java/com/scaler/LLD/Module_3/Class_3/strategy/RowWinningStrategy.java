package com.scaler.LLD.Module_3.Class_3.strategy;

import com.scaler.LLD.Module_3.Class_3.model.Board;
import com.scaler.LLD.Module_3.Class_3.model.Move;
import com.scaler.LLD.Module_3.Class_3.model.player.Player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * O(1) row check: one map per row counting each player's symbols in it. A player wins when their
 * count in the move's row reaches N.
 *
 * The counts are state, so checkWinner() also RECORDS the move:
 *  - call it exactly once per move (a second call for the same move counts it twice)
 *  - use a new instance for every game (a shared one carries counts from game to game)
 */
public class RowWinningStrategy implements WinningStrategy {

    private final List<Map<Player, Integer>> lookupTable;
    private final int boardSize;

    public RowWinningStrategy(int boardSize) {
        this.boardSize = boardSize;
        this.lookupTable = new ArrayList<>();

        for (int i = 0; i < boardSize; i++) {
            lookupTable.add(new HashMap<>());
        }
    }

    @Override
    public boolean checkWinner(Move move, Board board) {
        if (board.getSize() != boardSize) {
            throw new IllegalStateException("this strategy was built for a " + boardSize + "x" + boardSize
                    + " board, not " + board.getSize() + "x" + board.getSize());
        }
        int row = move.getCell().getRow();
        Player player = move.getPlayer();

        Map<Player, Integer> rowMap = lookupTable.get(row);

        int currentCount = rowMap.getOrDefault(player, 0);

        rowMap.put(player, currentCount + 1);

        return currentCount + 1 == boardSize;
    }
}
