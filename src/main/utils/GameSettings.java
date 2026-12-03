package main.utils;

import main.gameMap.GameMap;

public class GameSettings {
    private GameSettings() {

    }

    public static final int MIN_AMOUNT_RABBITS = 3;
    public static final int MIN_AMOUNT_GRASS = 5;
    private static final double MAX_RABBITS_DENSITY = 0.03;
    private static final double MAX_FOXES_DENSITY = 0.01;
    private static final double MAX_GRASS_DENSITY = 0.08;
    private static final double MAX_ROCKS_DENSITY = 0.01;
    private static final double MAX_TREES_DENSITY = 0.01;

    public static int calculateMaxAmountRabbits(GameMap gameMap) {
        return (int) (gameMap.getRow() * gameMap.getColumn() * MAX_RABBITS_DENSITY);

    }

    public static int calculateMaxAmountFoxes(GameMap gameMap) {
        return (int) (gameMap.getRow() * gameMap.getColumn() * MAX_FOXES_DENSITY);
    }

    public static int calculateMaxAmountGrass(GameMap gameMap) {
        return (int) (gameMap.getRow() * gameMap.getColumn() * MAX_GRASS_DENSITY);
    }

    public static int calculateMaxAmountRocks(GameMap gameMap) {
        return (int) (gameMap.getRow() * gameMap.getColumn() * MAX_ROCKS_DENSITY);
    }

    public static int calculateMaxAmountTrees(GameMap gameMap) {
        return (int) (gameMap.getRow() * gameMap.getColumn() * MAX_TREES_DENSITY);
    }
}
