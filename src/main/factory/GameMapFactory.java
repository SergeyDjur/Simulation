package main.factory;

import main.gameMap.GameMap;

public class GameMapFactory {
    public GameMap create(int row, int column) {
        if (row < 0 || column < 0) {
            throw new IllegalArgumentException("row value or column value must be more than zero");
        }
        return new GameMap(row, column);
    }

}
