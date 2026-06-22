package assignment4;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class TicTacToeServer {
    static void main() {
        try {
            TicTacToeService ticTacToeService = new TicTacToeServiceImpl();
            TicTacToeService ticTacToeServiceProxy = (TicTacToeService) UnicastRemoteObject.exportObject(ticTacToeService, 0);

            Registry registry = LocateRegistry.getRegistry();
            registry.rebind("TicTacToeServiceObj", ticTacToeServiceProxy);

            System.out.println("Tic tac toe service object registered. :)");
        } catch (Exception e) {
            System.out.println("Server exception: " + e);
            e.printStackTrace();
        }
    }
}
