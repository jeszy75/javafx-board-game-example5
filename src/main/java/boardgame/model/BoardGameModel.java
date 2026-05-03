package boardgame.model;

public interface BoardGameModel {

    int getSize();

    Square getSquare(int i, int j);

    int getNumberOfCoins();

    boolean isGameOver();

    void makeMove(int row, int col);

}
