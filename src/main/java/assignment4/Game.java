package assignment4;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Game extends Remote {

    boolean won(int playerId) throws RemoteException;

    boolean ended() throws RemoteException;

    void play(int move) throws RemoteException;

    boolean canPlay(int move) throws RemoteException;

    String getBoard() throws RemoteException;

    void waitForMyTurn(int playerId) throws RemoteException;

}
