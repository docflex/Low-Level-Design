package com.scaler.LLD.Module_3.Class_2.tictactoe.models;

/**
 * Undo, algorithm 3: everything needed to put the game back exactly as it was before a move.
 * One snapshot per move costs N x N cells of memory each, but undo is a constant-time swap.
 */
class GameSnapshot {
    private final Board board;
    private final int nextPlayerIndex;
    private final GameState gameState;
    private final Player winner;

    GameSnapshot(Board board, int nextPlayerIndex, GameState gameState, Player winner) {
        this.board = board;
        this.nextPlayerIndex = nextPlayerIndex;
        this.gameState = gameState;
        this.winner = winner;
    }

    Board getBoard() {
        return board;
    }

    int getNextPlayerIndex() {
        return nextPlayerIndex;
    }

    GameState getGameState() {
        return gameState;
    }

    Player getWinner() {
        return winner;
    }
}
