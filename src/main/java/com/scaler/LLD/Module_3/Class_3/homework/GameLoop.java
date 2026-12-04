package com.scaler.LLD.Module_3.Class_3.homework;

import com.scaler.LLD.Module_3.Class_3.model.Board;
import com.scaler.LLD.Module_3.Class_3.model.Cell;
import com.scaler.LLD.Module_3.Class_3.model.Game;
import com.scaler.LLD.Module_3.Class_3.model.Move;
import com.scaler.LLD.Module_3.Class_3.model.enums.CellState;
import com.scaler.LLD.Module_3.Class_3.model.enums.GameState;
import com.scaler.LLD.Module_3.Class_3.model.player.Player;
import com.scaler.LLD.Module_3.Class_3.strategy.WinningStrategy;

import java.util.Iterator;
import java.util.List;

/**
 * Homework solution: the game loop. While the game is IN_PROGRESS: the current player moves, the
 * winning strategies check the move, then the board is printed.
 *
 * Moves come from a planned list (there is no keyboard input here); a refused move is reported and
 * the same player plays their next planned cell. Next class moves "making a move" into Player, so
 * humans and bots can each decide their own moves.
 */
public class GameLoop {
    private final Game game;

    public GameLoop(Game game) {
        this.game = game;
    }

    public void run(List<int[]> plannedMoves) {
        Iterator<int[]> plan = plannedMoves.iterator();
        while (game.getGameState() == GameState.IN_PROGRESS && plan.hasNext()) {
            int[] cell = plan.next();
            Player player = game.getPlayers().get(game.getCurrentPlayer());
            try {
                playTurn(cell[0], cell[1]);
                System.out.println("  " + player + " -> (" + cell[0] + ", " + cell[1] + ")");
                BoardPrinter.print(game.getBoard());
            } catch (IllegalArgumentException e) {
                System.out.println("  " + player + " -> refused: " + e.getMessage() + "; same player again");
            }
        }
        System.out.println("  Result: " + (game.getGameState() == GameState.WON
                ? "WON by " + game.getWinner() : game.getGameState()));
    }

    /** One turn for the current player. Throws IllegalArgumentException if the cell can't be played. */
    public void playTurn(int row, int col) {
        Board board = game.getBoard();
        Cell cell = board.getCell(row, col);
        if (cell.getCellState() != CellState.EMPTY) {
            throw new IllegalArgumentException("(" + row + ", " + col + ") is already taken");
        }
        Player player = game.getPlayers().get(game.getCurrentPlayer());
        cell.setCellState(CellState.FILLED);
        cell.setPlayer(player);
        Move move = new Move(cell, player);
        game.getMoves().add(move);

        // Every strategy must see every move (no short-circuit): each keeps its own counts.
        boolean won = false;
        for (WinningStrategy strategy : game.getWinningStrategies()) {
            won |= strategy.checkWinner(move, board);
        }

        if (won) {
            game.setGameState(GameState.WON);
            game.setWinner(player);
        } else if (game.getMoves().size() == board.getSize() * board.getSize()) {
            game.setGameState(GameState.DRAW);
        } else {
            game.setCurrentPlayer((game.getCurrentPlayer() + 1) % game.getPlayers().size());
        }
    }
}
