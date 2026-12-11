package com.scaler.LLD.Module_3.Class_4.strategy.bot_playing;

import com.scaler.LLD.Module_3.Class_4.model.Board;
import com.scaler.LLD.Module_3.Class_4.model.Cell;
import com.scaler.LLD.Module_3.Class_4.model.Move;
import com.scaler.LLD.Module_3.Class_4.model.player.Player;

import java.util.List;

/**
 * Hard: minimax. Take a winning move if there is one; block the opponent's winning move if they have
 * one; otherwise try every move, assume the opponent then plays their best reply, and so on to the end
 * of the game -- and pick the move whose worst case is best.
 *
 * Scores (from the bot's side): a win is 10 - depth (sooner is better), a loss is depth - 10 (later is
 * better), a draw is 0. The full search is only affordable with few empty cells (a whole 3x3 game is
 * about 550 thousand positions); with more than MAX_SEARCH empty cells it falls back to the centre,
 * then the first empty cell.
 */
public class HardBot implements BotPlayingStrategy {
    static final int MAX_SEARCH = 9;

    @Override
    public Move makeMove(Board board, Player bot) {
        BotBoard copy = BotBoard.of(board, bot);
        List<int[]> empty = copy.emptyCells();
        if (empty.isEmpty()) {
            throw new IllegalStateException("No Moves Found");
        }
        int[] cell = copy.winningCell(BotBoard.ME);
        if (cell == null) {
            cell = copy.winningCell(BotBoard.OPPONENT);
        }
        if (cell == null) {
            cell = empty.size() <= MAX_SEARCH ? bestBySearch(copy) : centreOrFirst(copy, empty);
        }
        return new Move(new Cell(cell[0], cell[1]), null);
    }

    /** The minimax score of every empty cell (Integer.MIN_VALUE for filled ones) -- used to explain the choice. */
    public int[][] scoreEveryMove(Board board, Player bot) {
        BotBoard copy = BotBoard.of(board, bot);
        int[][] scores = new int[copy.n][copy.n];
        for (int[] row : scores) {
            java.util.Arrays.fill(row, Integer.MIN_VALUE);
        }
        for (int[] c : copy.emptyCells()) {
            scores[c[0]][c[1]] = scoreOf(copy, c);
        }
        return scores;
    }

    private int[] bestBySearch(BotBoard copy) {
        int[] best = null;
        int bestScore = Integer.MIN_VALUE;
        for (int[] c : copy.emptyCells()) {
            int score = scoreOf(copy, c);
            if (score > bestScore) {
                bestScore = score;
                best = c;
            }
        }
        return best;
    }

    private int scoreOf(BotBoard copy, int[] c) {
        copy.grid[c[0]][c[1]] = BotBoard.ME;
        int score = minimax(copy, BotBoard.OPPONENT, 1, c[0], c[1]);
        copy.grid[c[0]][c[1]] = BotBoard.EMPTY;
        return score;
    }

    /** `turn` is about to move; (lastR, lastC) is the move just made at this depth. */
    private int minimax(BotBoard copy, int turn, int depth, int lastR, int lastC) {
        if (copy.wins(lastR, lastC)) {
            return copy.grid[lastR][lastC] == BotBoard.ME ? 10 - depth : depth - 10;
        }
        List<int[]> empty = copy.emptyCells();
        if (empty.isEmpty()) {
            return 0;
        }
        boolean maximising = turn == BotBoard.ME;
        int best = maximising ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        for (int[] c : empty) {
            copy.grid[c[0]][c[1]] = turn;                                  // try the move
            int score = minimax(copy, maximising ? BotBoard.OPPONENT : BotBoard.ME, depth + 1, c[0], c[1]);
            copy.grid[c[0]][c[1]] = BotBoard.EMPTY;                        // undo it (backtracking)
            best = maximising ? Math.max(best, score) : Math.min(best, score);
        }
        return best;
    }

    private int[] centreOrFirst(BotBoard copy, List<int[]> empty) {
        int mid = copy.n / 2;
        if (copy.n % 2 == 1 && copy.grid[mid][mid] == BotBoard.EMPTY) {
            return new int[]{mid, mid};
        }
        return empty.get(0);
    }
}
