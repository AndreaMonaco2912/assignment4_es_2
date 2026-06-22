package assignment4;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class TicTacToeServiceImpl implements TicTacToeService{

    private final Map<String,Game> games = new HashMap<>();
    private final List<Game> startedGames = new ArrayList<>();

    @Override
    public Game joinGame(String name) throws RemoteException {
        Game game = games.get(name);
        startedGames.add(game);
        return game;
    }

    @Override
    public Game createGame(String name) throws RemoteException {
        Game game = new GameImpl();
        Game gameProxy = (Game) UnicastRemoteObject.exportObject(game, 0);
        games.put(name,gameProxy);
        return gameProxy;
    }

    @Override
    public boolean hasGameStarted(String name) throws RemoteException {
        return startedGames.contains(games.get(name));
    }
}
