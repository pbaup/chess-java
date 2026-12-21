# Hostage Chess (Java)

A Java implementation of **Hostage Chess** - a chess variant where captured pieces become
"hostages" that can be exchanged back onto the board. This started as a personal project,
with longer-term plans for a mobile and a web version.

## Structure

```
src/
  Main.java        entry point / game loop
  Board.java       board state and piece placement
  Game.java        game flow
  Player.java      player state
  Piece.java       shared piece behavior
  PieceTypes/      per-piece move rules (Pawn, Knight, Bishop, Rook, Queen, King)
ClassDiagram.uxf   UML class diagram (Umlet format)
```

## Build & run

Requires a JDK:

```bash
javac -d bin src/*.java src/PieceTypes/*.java
java -cp bin Main
```

## Status

Work in progress. Core board representation and per-piece move rules are implemented;
the Hostage Chess mechanics and a GUI are ongoing, with mobile and web versions planned.

## Author

Paul Allen Asumen
