package assignment4;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface TicTacToeService extends Remote {

    Game joinGame(String name) throws RemoteException;

    Game createGame(String name) throws RemoteException;

    void startGame(String name) throws RemoteException;

    void endGame(String name) throws RemoteException;


}
