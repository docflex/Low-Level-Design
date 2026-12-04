package com.scaler.LLD.Module_3.Class_4.model.player;

import com.scaler.LLD.Module_3.Class_4.model.Board;
import com.scaler.LLD.Module_3.Class_4.model.Cell;
import com.scaler.LLD.Module_3.Class_4.model.Move;
import com.scaler.LLD.Module_3.Class_4.model.Symbol;
import com.scaler.LLD.Module_3.Class_4.model.enums.CellState;
import com.scaler.LLD.Module_3.Class_4.model.enums.PlayerType;

import java.util.Scanner;

/**
 * A human types each move: row, then column. The 3-argument constructor reads the keyboard (to play
 * live); the 4-argument one reads from any Scanner -- the demos pass a Scanner over a string of
 * planned moves, so they run without anyone typing.
 */
public class HumanPlayer extends Player {
    private static Scanner console;
    private final Scanner input;

    public HumanPlayer(String name, int playerId, Symbol symbol) {
        this(name, playerId, symbol, null);
    }

    public HumanPlayer(String name, int playerId, Symbol symbol, Scanner input) {
        super(name, playerId, symbol, PlayerType.HUMAN);
        this.input = input;
    }

    @Override
    public Move makeMove(Board board) {
        Scanner sc = input != null ? input : console();
        System.out.println("Enter a Row: ");
        int row = sc.nextInt();
        System.out.println("Enter a Column: ");
        int col = sc.nextInt();
        System.out.println("  " + getName() + " plays (" + row + ", " + col + ")");

        Cell cell = new Cell(row, col);
        cell.setCellState(CellState.FILLED);
        cell.setPlayer(this);

        return new Move(
                cell,
                this
        );
    }

    private static synchronized Scanner console() {
        if (console == null) {
            console = new Scanner(System.in);
        }
        return console;
    }
}
