javafx-board-game-example5
==========================

Example project that demonstrates how to implement a board game in [JavaFX](https://openjfx.io/).

The project has a separate model detached from the graphical user interface. The `SimpleBoardGameModel` class is a memory-efficient implementation that does not use JavaFX properties. It is suitable for use in memory-intensive computations, such as search algorithms. To make the model graphical user interface-friendly, `JFXBoardGameModel` wraps a `BoardGameModel` instance and exposes all of its data as JavaFX properties. The properties can be bound to the GUI, so that each change to the model automatically updates the GUI. The data in `BoardGameModel` and `JFXBoardGameModel` is kept in sync by carefully overriding the method responsible for the state change, i.e., `makeMove()`. `JFXBoardGameModel` implements the decorator design pattern that uses object composition. Remember that composition has several advantages over inheritance. For example, it has a more predictable initialization order. It is also more flexible, since it can be used with different `BoardGameModel` implementations.
