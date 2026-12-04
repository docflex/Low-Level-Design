package com.scaler.LLD.Module_3.Class_4.model;

import com.scaler.LLD.Module_3.Class_4.model.enums.GameState;
import com.scaler.LLD.Module_3.Class_4.model.enums.PlayerType;
import com.scaler.LLD.Module_3.Class_4.model.player.Player;
import com.scaler.LLD.Module_3.Class_4.strategy.winning.WinningStrategy;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Game {
    private Board board;
    private List<Player> players;
    private List<Move> moves;
    private Player winner;
    private int currentPlayer;
    private GameState gameState;
    private List<WinningStrategy> winningStrategies;

    public static Builder getBuilder() {
        return new Builder();
    }

    private Game(int boardSize,
                 List<Player> players,
                 List<WinningStrategy> winningStrategies) {
        this.board = new Board(boardSize);
        this.players = players;
        this.moves = new ArrayList<>();
        this.currentPlayer = 0;
        this.gameState = GameState.IN_PROGRESS;
        this.winningStrategies = winningStrategies;
    }

    /**
     * One turn. The current player decides a move (a human types it, a bot computes it), the board
     * places it, every winning strategy sees it, then: WON, DRAW, or the next player's turn.
     * An invalid human move is retried in a loop (not by calling makeMove() again, which would grow
     * the call stack); a bot that makes an invalid move is a bug, so that throws instead.
     */
    public void makeMove() {
        Player player = players.get(currentPlayer);

        System.out.println("It is " + player.getName() + "'s turn");

        while (true) {
            Move move = player.makeMove(this.board);
            try {
                board.updateBoard(move);
            } catch (IllegalStateException exception) {
                if (player.getType() == PlayerType.BOT) {
                    throw exception;
                }
                System.out.println("Wrong State: " + exception.getMessage());
                System.out.println("Try Again!!");
                continue;
            }

            moves.add(move);                     // every move, including the winning / last one (for undo)

            if (checkWinner(move)) {
                gameState = GameState.WON;
                winner = player;
                return;
            }

            if (gameDrawn()) {
                gameState = GameState.DRAW;
                return;
            }

            currentPlayer = (currentPlayer + 1) % players.size();
            return;
        }
    }

    private boolean gameDrawn() {
        return board.isDraw();
    }

    /** Every strategy must see every move -- each keeps its own counts -- so no || short-circuit here. */
    private boolean checkWinner(Move move) {
        boolean hasWon = false;
        for (WinningStrategy strategy : winningStrategies) {
            hasWon = strategy.checkWinner(move, board) | hasWon;
        }
        return hasWon;
    }

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public List<Move> getMoves() {
        return moves;
    }

    public void setMoves(List<Move> moves) {
        this.moves = moves;
    }

    public Player getWinner() {
        return winner;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public int getCurrentPlayer() {
        return currentPlayer;
    }

    public void setCurrentPlayer(int currentPlayer) {
        this.currentPlayer = currentPlayer;
    }

    public GameState getGameState() {
        return gameState;
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    public List<WinningStrategy> getWinningStrategies() {
        return winningStrategies;
    }

    public void setWinningStrategies(List<WinningStrategy> winningStrategies) {
        this.winningStrategies = winningStrategies;
    }

    public static class Builder {
        private int boardSize;
        private List<Player> players;
        private List<WinningStrategy> winningStrategies;

        public Builder setBoardSize(int boardSize) {
            this.boardSize = boardSize;
            return this;
        }

        public Builder setPlayers(List<Player> players) {
            this.players = players;
            return this;
        }

        public Builder setWinningStrategies(List<WinningStrategy> winningStrategies) {
            this.winningStrategies = winningStrategies;
            return this;
        }

        public Game build() {
            validate();
            return new Game(boardSize, players, winningStrategies);
        }

        private void validate() {
            if (boardSize > 255 || boardSize < 3) {
                throw new IllegalArgumentException("Board Size should be in Range of 3 to 255");
            }
            if (players == null || players.size() >= boardSize || players.size() < 2) {
                throw new IllegalArgumentException("Number of Players cannot Exceed or Equal Board Size or be less than 2");
            }
            if (winningStrategies == null || winningStrategies.isEmpty()) {
                throw new IllegalArgumentException("Winning Strategies Cannot be Empty");
            }
            Set<Symbol> symbols = new HashSet<>();
            for (Player player : players) {
                if (!symbols.add(player.getSymbol())) {
                    throw new IllegalArgumentException("Two players cannot have the same symbol: " + player.getSymbol());
                }
            }
            if (players.stream().filter(p -> p.getType() == PlayerType.BOT).count() > 1) {
                throw new IllegalArgumentException("At most one bot per game");
            }
        }
    }
}
