package assignment4;

import java.io.InputStreamReader;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.io.BufferedReader;

public class Player {

    private static final String OBJ_NAME = "TicTacToeServiceObj";
    private static final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    static void main(String[] args) {
        boolean createGame = args[0].equals("C");
        String gameName = args[1];
        String host = (args.length < 3) ? null : args[2];

        try {
            Registry registry = LocateRegistry.getRegistry(host);
            TicTacToeService ticTacToeService = (TicTacToeService) registry.lookup(OBJ_NAME);

            Game game;
            if (createGame) {
                game = ticTacToeService.createGame(gameName);
                if (game == null) {
                    System.err.println("Game name already taken!");
                    return;
                }
                System.out.println("Game created! Waiting for game to start...");
                game.waitForStart();
            } else {
                System.out.println("Joining game...");
                game = ticTacToeService.joinGame(gameName);
                if (game == null) {
                    System.err.println("Game not existent or already started!");
                    return;
                }
                ticTacToeService.startGame(gameName);
            }

            boolean isMyTurn = createGame;
            int playerId = createGame ? 0 : 1;
            System.out.println("You have " + (createGame ? "X" : "O"));

            while (!game.ended()) {
                if (isMyTurn) {
                    String board = game.getBoard();
                    System.out.println("Board: ");
                    System.out.println(board);
                    System.out.println("Your turn: ");
                    int move;
                    do {
                        move = Integer.parseInt(reader.readLine());
                        if (game.canPlay(move)) break;
                        System.out.println("Illegal move!");
                    } while (true);
                    game.play(move);
                    isMyTurn = false;
                } else {
                    game.waitForMyTurn(playerId);
                    isMyTurn = true;
                }
            }
            if (game.won(playerId)) {
                System.out.println("Congratulations!");
                ticTacToeService.endGame(gameName);
            } else {
                System.out.println("You lost!");
            }

        } catch (Exception e) {
            System.err.println("Client exception: " + e);
            e.printStackTrace();
        }
    }
}
