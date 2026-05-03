package boardgame.model;

import javafx.beans.property.ReadOnlyIntegerProperty;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyObjectWrapper;

public class JFXBoardGameModel extends BoardGameModelDecorator {

    private final ReadOnlyObjectWrapper<Square>[][] boardWrapper;

    private final ReadOnlyIntegerWrapper numberOfCoinsWrapper;

    public JFXBoardGameModel(BoardGameModel model) {
        super(model);
        boardWrapper = new ReadOnlyObjectWrapper[model.getSize()][model.getSize()];
        for (var i = 0; i < model.getSize(); i++) {
            for (var j = 0; j < model.getSize(); j++) {
                boardWrapper[i][j] = new ReadOnlyObjectWrapper<>(model.getSquare(i, j));
            }
        }
        numberOfCoinsWrapper = new ReadOnlyIntegerWrapper(model.getNumberOfCoins());
    }

    public ReadOnlyObjectProperty<Square> squareProperty(int row, int col) {
        return boardWrapper[row][col].getReadOnlyProperty();
    }

    public ReadOnlyIntegerProperty numberOfCoinsProperty() {
        return numberOfCoinsWrapper.getReadOnlyProperty();
    }

    @Override
    public Square getSquare(int row, int col) {
        return boardWrapper[row][col].get();
    }

    @Override
    public int getNumberOfCoins() {
        return numberOfCoinsWrapper.get();
    }

    @Override
    public void makeMove(int row, int col) {
        model.makeMove(row, col);
        boardWrapper[row][col].set(model.getSquare(row, col));
        numberOfCoinsWrapper.set(model.getNumberOfCoins());
    }

    static void main(String[] args) {
        var model = new JFXBoardGameModel(new SimpleBoardGameModel());
        System.out.println(model);
    }

}
