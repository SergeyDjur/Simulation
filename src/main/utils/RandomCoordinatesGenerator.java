package main.utils;

import main.Coordinates;
import main.gamemap.GameMap;

import java.util.Random;

public class RandomCoordinatesGenerator {
    private RandomCoordinatesGenerator() {

    }

    private static final Random random = new Random();

    public static Coordinates generate(GameMap gameMap) {
        int rowPosition = random.nextInt(gameMap.getWidth());
        int columnPosition = random.nextInt(gameMap.getHeight());
        return new Coordinates(rowPosition, columnPosition);

    }

}
