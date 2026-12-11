package com.scaler.LLD.Module_3.Class_4.strategy.winning;

import com.scaler.LLD.Module_3.Class_4.model.Board;
import com.scaler.LLD.Module_3.Class_4.model.Move;
import com.scaler.LLD.Module_3.Class_4.model.player.Player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * O(1) column check: one count map per column, counting each player's symbols in it. A player wins when
 * their count reaches N. The counts are state, so checkWinner() also RECORDS the move: call it once
 * per move, and use a new instance for every game.
 */
public class ColumnWinningStrategy implements WinningStrategy {

    private final List<Map<Player, Integer>> lookupTable;
    private final int boardSize;

    public ColumnWinningStrategy(int boardSize) {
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
        int col = move.getCell().getCol();
        Player player = move.getPlayer();

        Map<Player, Integer> colMap = lookupTable.get(col);

        int currentCount = colMap.getOrDefault(player, 0);

        colMap.put(player, currentCount + 1);

        return currentCount + 1 == boardSize;
    }
}
