package assignment4;

import java.rmi.RemoteException;
import java.util.concurrent.Semaphore;

public class GameImpl implements Game {

    private static final int EMPTY_CELL = -1;

    private final Semaphore turnSemaphore = new Semaphore(0);
    private final Semaphore startSemaphore = new Semaphore(0);
    private final int[][] board = {{EMPTY_CELL, EMPTY_CELL, EMPTY_CELL}, {EMPTY_CELL, EMPTY_CELL, EMPTY_CELL}, {EMPTY_CELL, EMPTY_CELL, EMPTY_CELL}};
    private int playerId;

    public GameImpl() {
        this.playerId = 0;
    }

    @Override
    public void start() throws RemoteException {
        startSemaphore.release();
    }

    @Override
    public boolean won(int playerId) throws RemoteException {
        for (int row = 0; row < 3; row++) {
            if (board[row][0] == board[row][1] && board[row][1] == board[row][2] && board[row][0] == playerId) return true;
        }
        for (int col = 0; col < 3; col++) {
            if (board[0][col] == board[1][col] && board[1][col] == board[2][col] && board[0][col] == playerId) return true;
        }
        if (board[0][0] == board[1][1] && board[1][1] == board[2][2] && board[0][0] == playerId) return true;
        if (board[2][0] == board[1][1] && board[1][1] == board[0][2] && board[2][0] == playerId) return true;
        return false;
    }

    @Override
    public boolean ended() throws RemoteException {
        boolean firstPlayerWon = won(0);
        boolean secondPlayerWon = won(1);
        boolean allFilled = true;
        for(int row=0; row<3; row++){
            for(int col=0; col<3; col++){
                allFilled &= board[row][col] != EMPTY_CELL;
            }
        }
        return allFilled || firstPlayerWon || secondPlayerWon;
    }

    @Override
    public void play(int move) throws RemoteException {
        int row = move / 3;
        int col = move % 3;
        board[row][col] = this.playerId;
        this.playerId = 1-this.playerId;
        this.turnSemaphore.release();
    }

    @Override
    public boolean canPlay(int move) throws RemoteException {
        int row = move / 3;
        int col = move % 3;
        return board[row][col] == EMPTY_CELL;
    }

    @Override
    public String getBoard() throws RemoteException {
        StringBuilder boardString = new StringBuilder();
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                boardString.append(board[row][col] == EMPTY_CELL ? "-" : board[row][col] == 0 ? "X" : "O");
                boardString.append(" ");
            }
            boardString.append("\n");
        }
        return boardString.toString();
    }

    @Override
    public void waitForMyTurn(int playerId) throws RemoteException {
        try {
            this.turnSemaphore.acquire();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void waitForStart() throws RemoteException {
        try {
            this.startSemaphore.acquire();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
