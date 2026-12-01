# Chess Game

**Developers:** Robert Smith and Adrian Martinez  
**Course:** CS 3354.004 – Group Project  
**Instructor:** Dr. Dayuan Chen  
**Repository:** [star-grazers](https://github.com/red81txstate/star-grazers)

## Overview

A chess game developed in Java, progressing from a console-based implementation to a fully integrated graphical application using Java Swing.

The project was developed in three phases, beginning with backend chess logic, followed by GUI development, and concluding with the integration of both components into a functional chess game.

## Phase 3 – Integrated Chess Game

Phase 3 integrates the backend chess logic with the Java Swing GUI, allowing players to play a functional game of chess through an interactive interface.

### Features Implemented

- **Legal Move Validation:** Pieces must follow their respective movement rules, and moves cannot leave the player's own king in check.
- **Illegal Move Prevention:** Invalid moves are rejected with a dialog. The board remains unchanged, and the turn does not switch.
- **Captures:** Players can capture opposing pieces through legal moves.
- **Turn Management:** White and Black alternate turns after successful moves.
- **Check Detection:** The GUI indicates when a player's king is in check through the status bar.
- **Checkmate Detection:** The game ends when a player is checkmated rather than when their king is captured.
- **Winner Announcement:** A dialog announces the winner when checkmate occurs.
- **Move History:** Players can view the history of moves made during the game.
- **Undo:** Players can undo previous moves.
- **Customizable Settings:** Players can change board and piece colors through the Settings window.

### Optional Rules and Limitations

The following optional chess rules and draw conditions were not implemented:

- Castling
- En passant
- Pawn promotion
- Stalemate detection
- Other draw conditions

The game implements the required core chess functionality but does not support every official chess rule or draw condition.

## Phase 2 – Graphical User Interface

Phase 2 introduced a Java Swing graphical interface on top of the backend chess model developed in Phase 1.

### Features Implemented

- 8×8 chessboard with alternating light and dark squares.
- Standard chess starting position.
- Distinct symbols representing each chess piece.
- Click-to-move functionality (select a piece, then select its destination).
- Capturing opposing pieces.
- Settings window for board and piece customization.
- Move history panel.

At this stage, movement validation was not required by the assignment. The simplified king-capture endgame was subsequently replaced by checkmate detection in Phase 3.

## Phase 1 – Console Chess Backend

Phase 1 established the foundational chess logic using Java.

### Features Implemented

- 8×8 board with standard starting position.
- Console-based board display with file and rank labels.
- Abstract `Piece` class with six chess piece subclasses:
  - Pawn
  - Rook
  - Knight
  - Bishop
  - Queen
  - King
- Piece-specific movement validation through `possibleMoves()`.
- Turn management, with White moving first.
- Input parsing supporting case-insensitive coordinates.
- Basic move validation, including bounds checking, ownership checking, and prevention of capturing one's own pieces.
- Error handling for invalid input and moves.

### Console Gameplay

Players enter moves using the following format:

`FROM TO`

Example:

`E2 E4`

The program accepts uppercase and lowercase coordinates. Players can enter `quit` or `exit` to end the game.

## UML Class Diagram

A UML class diagram is included with the Phase 3 submission to illustrate the project's architecture.

The diagram represents:

- Major classes and their responsibilities.
- Important attributes and methods.
- Access specifiers.
- Inheritance relationships between chess pieces.
- Associations between GUI and backend components.
- The integration between the graphical interface and the underlying chess logic.

## Environment and Dependencies

- **Language:** Java
- **Minimum Version:** Java 11
- **Tested Version:** Java 17
- **GUI Framework:** Java Swing
- **Build Tool:** None required
- **External Libraries:** None

## How to Compile and Run

From the project root directory (the folder containing `src`):

### Run the GUI Application

Compile:

```bash
javac -d out -sourcepath src src/gui/ChessGUI.java
```

Run:

```bash
java -cp out gui.ChessGUI
```

### Run the Console Application

Compile:

```bash
javac -d out $(find src -name "*.java")
```

Run:

```bash
java -cp out Main
```

## Documentation

Javadoc comments are provided throughout the project for public classes and methods.

Generate HTML documentation using:

```bash
javadoc -d docs/api -sourcepath src $(find src -name "*.java")
```

---

**Project Repository:** [https://github.com/red81txstate/star-grazers](https://github.com/red81txstate/star-grazers)