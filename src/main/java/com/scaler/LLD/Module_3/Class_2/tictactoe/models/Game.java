package com.scaler.LLD.Module_3.Class_2.tictactoe.models;

import com.scaler.LLD.Module_3.Class_2.tictactoe.strategies.winning.WinningStrategy;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * One game of N x N Tic Tac Toe.
 *   Game ◆── Board        the game creates its board
 *   Game ◇── Player       players are passed in and outlive the game
 *   Game ──> WinningStrategy   the rules are injected, so a new rule never changes this class
 * Only GameBuilder can create a Game, and it refuses invalid set-ups.
 */
public class Game {
    private Board board;
    private final List<Player> players;
    private final List<WinningStrategy> winningStrategies;
    private final List<Move> moves = new ArrayList<>();
    private final Deque<GameSnapshot> snapshots = new ArrayDeque<>();
    private GameState gameState = GameState.IN_PROGRESS;
    private int nextPlayerIndex;
    private Player winner;

    private Game(GameBuilder builder) {
        this.board = new Board(builder.size);
        for (int[] cell : builder.blockedCells) {
            board.getCell(cell[0], cell[1]).block();
        }
        this.players = List.copyOf(builder.players);
        this.winningStrategies = List.copyOf(builder.winningStrategies);
    }

    public static GameBuilder builder() {
        return new GameBuilder();
    }

    /** The current player plays at (row, col). */
    public Move makeMove(int row, int col) {
        if (gameState != GameState.IN_PROGRESS) {
            throw new IllegalStateException("the game is over (" + gameState + ")");
        }
        Player player = getCurrentPlayer();
        Cell cell = board.getCell(row, col);
        if (cell.getCellState() != CellState.EMPTY) {
            throw new IllegalArgumentException("(" + row + ", " + col + ") is " + cell.getCellState());
        }
        snapshots.push(new GameSnapshot(board.copy(), nextPlayerIndex, gameState, winner));

        cell.fill(player.getSymbol());
        Move move = new Move(row, col, player);
        moves.add(move);
        if (isWinningMove(move)) {
            gameState = GameState.WON;
            winner = player;
        } else if (board.isFull()) {
            gameState = GameState.DRAW;
        } else {
            nextPlayerIndex = (nextPlayerIndex + 1) % players.size();
        }
        return move;
    }

    /** The current player must be a bot: it decides, then plays like anyone else. */
    public Move makeBotMove() {
        if (!(getCurrentPlayer() instanceof BotPlayer bot)) {
            throw new IllegalStateException("it's " + getCurrentPlayer().getName() + "'s turn, not a bot's");
        }
        Move decided = bot.decideMove(board.copy(), players, winningStrategies);
        return makeMove(decided.getRow(), decided.getCol());
    }

    /** Global undo (requirement 7): anyone can undo the last move. Restores the snapshot taken before it. */
    public Move undo() {
        if (moves.isEmpty()) {
            throw new IllegalStateException("nothing to undo");
        }
        GameSnapshot snapshot = snapshots.pop();
        board = snapshot.getBoard();
        nextPlayerIndex = snapshot.getNextPlayerIndex();
        gameState = snapshot.getGameState();
        winner = snapshot.getWinner();
        return moves.remove(moves.size() - 1);
    }

    private boolean isWinningMove(Move move) {
        for (WinningStrategy strategy : winningStrategies) {
            if (strategy.isWinningMove(board, move)) {
                return true;
            }
        }
        return false;
    }

    public Player getCurrentPlayer() {
        return players.get(nextPlayerIndex);
    }

    /** A copy: nobody outside the game can change the real board. */
    public Board getBoard() {
        return board.copy();
    }

    public List<Player> getPlayers() {
        return players;
    }

    public List<Move> getMoves() {
        return List.copyOf(moves);
    }

    public GameState getGameState() {
        return gameState;
    }

    public Player getWinner() {
        return winner;
    }

    /**
     * Requirements 2-4 are checked here, so an invalid game can never exist: board at least 3x3,
     * 2 to N-1 players, every symbol different, at most one bot, at least one winning rule.
     */
    public static class GameBuilder {
        private int size;
        private final List<Player> players = new ArrayList<>();
        private final List<WinningStrategy> winningStrategies = new ArrayList<>();
        private final List<int[]> blockedCells = new ArrayList<>();

        private GameBuilder() {
        }

        public GameBuilder size(int size) {
            this.size = size;
            return this;
        }

        public GameBuilder addPlayer(Player player) {
            players.add(player);
            return this;
        }

        public GameBuilder addWinningStrategy(WinningStrategy winningStrategy) {
            winningStrategies.add(winningStrategy);
            return this;
        }

        public GameBuilder blockedCell(int row, int col) {
            blockedCells.add(new int[]{row, col});
            return this;
        }

        public Game build() {
            validate();
            return new Game(this);
        }

        private void validate() {
            if (size < 3) {
                throw new IllegalArgumentException("the board must be at least 3x3, got " + size + "x" + size);
            }
            if (players.size() < 2 || players.size() > size - 1) {
                throw new IllegalArgumentException("a " + size + "x" + size + " board takes 2 to " + (size - 1)
                        + " players, got " + players.size());
            }
            Set<Symbol> symbols = new HashSet<>();
            for (Player player : players) {
                if (!symbols.add(player.getSymbol())) {
                    throw new IllegalArgumentException("two players chose the symbol " + player.getSymbol());
                }
            }
            long bots = players.stream().filter(p -> p.getPlayerType() == PlayerType.BOT).count();
            if (bots > 1) {
                throw new IllegalArgumentException("at most 1 bot per game, got " + bots);
            }
            if (winningStrategies.isEmpty()) {
                throw new IllegalArgumentException("add at least one winning strategy, or nobody can ever win");
            }
            for (int[] cell : blockedCells) {
                if (cell[0] < 0 || cell[0] >= size || cell[1] < 0 || cell[1] >= size) {
                    throw new IllegalArgumentException("blocked cell (" + cell[0] + ", " + cell[1] + ") is off the board");
                }
            }
        }
    }
}
