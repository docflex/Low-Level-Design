package com.scaler.LLD.Module_3.Class_2.tictactoe;

import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Board;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Game;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Move;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Player;
import com.scaler.LLD.Module_3.Class_2.tictactoe.models.Symbol;
import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning.RowWinningStrategy;
import com.scaler.LLD.Module_3.Class_2.tictactoe.views.BoardView;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import static com.scaler.LLD.Module_3.Class_2.tictactoe.factories.PlayerFactory.createHuman;

/**
 * The three ways to undo the last move, run on the same 4-move game. All three must give the same board.
 *  1. A stack of moves: pop the last move and clear its cell
 *  2. Replay: start from an empty board and replay the first n - 1 moves
 *  3. Snapshots: keep a copy of the board before every move and restore the last one (what Game does)
 */
public class UndoAlgorithmsDemo {
    public static void main(String[] args) {
        Player alice = createHuman("Alice", new Symbol("X", "Cross"));
        Player bob = createHuman("Bob", new Symbol("O", "Nought"));
        int[][] cells = {{0, 0}, {1, 1}, {0, 2}, {2, 0}};
        int n = 3;

        System.out.println("=== The game: 4 moves on a 3x3 board ===");
        Game game = Game.builder().size(n).addPlayer(alice).addPlayer(bob)
                .addWinningStrategy(new RowWinningStrategy()).build();
        for (int[] cell : cells) {
            System.out.println("  " + game.makeMove(cell[0], cell[1]));
        }
        List<Move> moves = game.getMoves();
        System.out.print(BoardView.render(game.getBoard()));

        System.out.println("\n=== Algo 1: stack of moves -- pop, clear one cell ===");
        Board board1 = new Board(n);
        Deque<Move> stack = new ArrayDeque<>();
        for (Move move : moves) {
            board1.getCell(move.getRow(), move.getCol()).fill(move.getPlayer().getSymbol());
            stack.push(move);
        }
        Move undone = stack.pop();
        board1.getCell(undone.getRow(), undone.getCol()).clear();
        System.out.println("  undid " + undone + ": 1 cell changed");
        System.out.print(BoardView.render(board1));

        System.out.println("\n=== Algo 2: replay the first n - 1 moves on an empty board ===");
        Board board2 = new Board(n);
        List<Move> keep = new ArrayList<>(moves.subList(0, moves.size() - 1));
        for (Move move : keep) {
            board2.getCell(move.getRow(), move.getCol()).fill(move.getPlayer().getSymbol());
        }
        System.out.println("  replayed " + keep.size() + " moves: O(moves) per undo");
        System.out.print(BoardView.render(board2));

        System.out.println("\n=== Algo 3: snapshots -- restore the board saved before the last move ===");
        System.out.println("  memory used: " + moves.size() + " snapshots x " + (n * n) + " cells = "
                + moves.size() * n * n + " cells; the undo itself is one swap");
        System.out.println("  Game.undo() -> removed " + game.undo());
        Board board3 = game.getBoard();
        System.out.print(BoardView.render(board3));

        boolean same = BoardView.render(board1).equals(BoardView.render(board2))
                && BoardView.render(board2).equals(BoardView.render(board3));
        System.out.println("\n  all three boards identical: " + same + "; next turn: " + game.getCurrentPlayer().getName());
    }
}
