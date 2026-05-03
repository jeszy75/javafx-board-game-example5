package boardgame.model;

public class BoardGameModelDecorator implements BoardGameModel {

    protected BoardGameModel model;

    public BoardGameModelDecorator(BoardGameModel model) {
        this.model = model;
    }

    @Override
    public int getSize() {
        return model.getSize();
    }

    @Override
    public Square getSquare(int i, int j) {
        return model.getSquare(i, j);
    }

    @Override
    public int getNumberOfCoins() {
        return model.getNumberOfCoins();
    }

    @Override
    public boolean isGameOver() {
        return model.isGameOver();
    }

    @Override
    public void makeMove(int row, int col) {
        model.makeMove(row, col);
    }

    @Override
    public String toString() {
        return model.toString();
    }

}
