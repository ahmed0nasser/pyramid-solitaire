# Pyramid Solitaire

This project is an implementation of the classic card game Pyramid Solitaire, with a few variations. It is written in Java and follows the Model-View-Controller (MVC) design pattern.

## Features

*   **Classic Pyramid Solitaire**: The standard version of the game.
*   **Relaxed Pyramid Solitaire**: A variation with more flexible rules for removing cards.
*   **Tri-Peaks Pyramid Solitaire**: A variation with a different pyramid shape and a double deck of cards.
*   **Textual User Interface**: The game is played through a textual interface in the console.

## How to Play

The goal of Pyramid Solitaire is to remove all the cards from the pyramid. Cards can be removed in pairs that sum to 13. Kings are worth 13 and can be removed by themselves.

The value of the cards are as follows:
*   **Ace**: 1
*   **2-10**: Face value
*   **Jack**: 11
*   **Queen**: 12
*   **King**: 13

### Game Variations

*   **Basic Pyramid Solitaire**: The standard rules apply. A card can be removed only if it is not covered by any other card.
*   **Relaxed Pyramid Solitaire**: In this version, a card can be removed if it is covered by only one other card, and the sum of the values of these two cards is 13.
*   **Tri-Peaks Pyramid Solitaire**: This version uses a larger, three-peaked pyramid and a double deck of 104 cards.

## How to Run

1.  **Compile the source code:**
    ```bash
    javac -d out/ src/PyramidSolitaire.java src/cs3500/pyramidsolitaire/*/*.java src/cs3500/pyramidsolitaire/*/*/*.java
    ```

2.  **Run the game:**
    ```bash
    java -cp out/ PyramidSolitaire <game_type> [num_rows] [num_draw]
    ```

    *   `<game_type>`: `basic`, `relaxed`, or `tripeaks`
    *   `[num_rows]` (optional): The number of rows in the pyramid. The default is 7.
    *   `[num_draw]` (optional): The number of draw cards available at a time. The default is 3.

    **Example:**
    ```bash
    java -cp out/ PyramidSolitaire basic 7 3
    ```

## Project Structure

The project is organized into the following packages:

*   `cs3500.pyramidsolitaire.model`: Contains the game logic and data models.
    *   `hw02`: The basic implementation of the Pyramid Solitaire game.
    *   `hw04`: Extends the basic model with the `RelaxedPyramidSolitaire` and `TriPeaksPyramidSolitaire` variations.
*   `cs3500.pyramidsolitaire.view`: Contains the textual view for rendering the game state.
*   `cs3500.pyramidsolitaire.controller`: Contains the controller for handling user input and orchestrating the game.
*   `PyramidSolitaire.java`: The main class and entry point for the application.

## UML Diagram and Design Explanation

[UML Diagram](imgs/playing_with_cards_design.webp)

The project follows a Model-View-Controller (MVC) architecture to separate concerns and promote modularity.

### Model

The **Model** encapsulates the core game logic and state.
- `PyramidSolitaireModel<K>`: An interface that defines the contract for any Pyramid Solitaire game. It is generic over the type of card `K`.
- `BasicPyramidSolitaire`: The standard implementation of the game.
- `RelaxedPyramidSolitaire`: A variation that allows removing a card if it's covered by only one other card and their values sum to 13.
- `TriPeaksPyramidSolitaire`: A variation with a different board layout and a double deck of cards.
- `PyramidSolitaireCreator`: A factory class with a `create` method that instantiates the desired game model (`basic`, `relaxed`, or `tripeaks`) based on user input. This avoids coupling the main application logic to concrete model implementations.

### View

The **View** is responsible for presenting the game state to the user.
- `PyramidSolitaireView`: An interface for rendering the game board.
- `PyramidSolitaireTextualView`: A concrete implementation that generates a string representation of the game for display in a console.

### Controller

The **Controller** handles user interaction and orchestrates the flow of the game.
- `PyramidSolitaireController`: An interface that defines the controller's responsibilities.
- `PyramidSolitaireTextualController`: A concrete implementation that reads text-based commands from an input stream, validates them, and executes the corresponding actions on the model. It then instructs the view to render the updated game state.

### Main

The `PyramidSolitaire` class contains the `main` method, which serves as the entry point. It parses command-line arguments, uses the `PyramidSolitaireCreator` to build the appropriate game model, and then wires the model, view, and controller together to start the game.

## Testing

The project includes a suite of JUnit tests. To run the tests, you will need to have JUnit installed and configured in your IDE or on the command line. The test files are located in the `test/` directory.
