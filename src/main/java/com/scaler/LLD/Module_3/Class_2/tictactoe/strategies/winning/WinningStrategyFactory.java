package com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning;

/** Factory: turns a configured rule name into the strategy object. */
public class WinningStrategyFactory {
    private WinningStrategyFactory() {
    }

    public static WinningStrategy get(WinningStrategyType type) {
        return switch (type) {
            case ROW -> new RowWinningStrategy();
            case COLUMN -> new ColumnWinningStrategy();
            case DIAGONAL -> new DiagonalWinningStrategy();
            case BLOCK_2X2 -> new BlockWinningStrategy();
        };
    }
}
