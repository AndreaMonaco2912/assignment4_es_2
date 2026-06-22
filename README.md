# TicTacToeService

## How to run

Build:
```
./gradlew build
```

### rmiregistry
```
cd build/classes/java/main
rmiregistry
```

### Server

```
java src/main/java/assignment4/TicTacToeServer.java
```

### Players

Players can create or join games.

#### Creating a game
```
java src/main/java/assignment4/Player.java C <name> <host>
```
(`host` can be omitted)

#### Joining a game
```
java src/main/java/assignment4/Player.java J <name> <host>
```
(`host` can be omitted)

## How to play

Input is read via a line on standard input. Cells are numbered 0 to 8.
The player who created the game is the first to play and has `X`, the other has `O`.

Example:
```
You have X
Your turn: 
> 1
Board: 
- X - 
- - - 
- - -
```

TODO: guardare il busy waiting per aspettare l'inizio della partita