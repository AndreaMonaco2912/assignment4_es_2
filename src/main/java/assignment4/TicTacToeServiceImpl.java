package assignment4;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TicTacToeServiceImpl implements TicTacToeService {

    private final Map<String, Game> games = new HashMap<>();
    private final List<Game> startedGames = new ArrayList<>();

    @Override
    public synchronized Game joinGame(String name) throws RemoteException {
        Game game = games.get(name);
        if (game == null || startedGames.contains(game)) {
            return null;
        }
        return game;
    }

    @Override
    public synchronized Game createGame(String name) throws RemoteException {
        if (games.containsKey(name)) return null;
        Game game = new GameImpl();
        Game gameProxy = (Game) UnicastRemoteObject.exportObject(game, 0);
        games.put(name, gameProxy);
        return gameProxy;
    }

    @Override
    public synchronized void startGame(String name) throws RemoteException {
        if(!games.containsKey(name)) return;
        Game game = games.get(name);
        game.start();
        startedGames.add(game);
    }

    @Override
    public synchronized void endGame(String name) throws RemoteException {
        Game game = games.get(name);
        startedGames.remove(game);
        games.remove(name);
    }
}
