package com.scaler.LLD.Module_3.Class_4.strategy.bot_playing;

import com.scaler.LLD.Module_3.Class_4.model.Board;
import com.scaler.LLD.Module_3.Class_4.model.Cell;
import com.scaler.LLD.Module_3.Class_4.model.Move;
import com.scaler.LLD.Module_3.Class_4.model.player.Player;

/**
 * Medium (one move of lookahead): win now if it can, otherwise block an opponent who could win next
 * move, otherwise the first empty cell. It never looks further ahead -- that's what Hard does.
 */
public class MediumBot implements BotPlayingStrategy {
    @Override
    public Move makeMove(Board board, Player bot) {
        BotBoard copy = BotBoard.of(board, bot);
        int[] cell = copy.winningCell(BotBoard.ME);
        if (cell == null) {
            cell = copy.winningCell(BotBoard.OPPONENT);
        }
        if (cell == null) {
            if (copy.emptyCells().isEmpty()) {
                throw new IllegalStateException("No Moves Found");
            }
            cell = copy.emptyCells().get(0);
        }
        return new Move(new Cell(cell[0], cell[1]), null);
    }
}
