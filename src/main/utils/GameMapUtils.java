package main.utils;

import main.Coordinates;
import main.entity.Creature;
import main.entity.Entity;
import main.entity.Grass;
import main.entity.Rabbit;
import main.gameMap.GameMap;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GameMapUtils {
    private GameMapUtils() {

    }

    public static void validate(GameMap gameMap, Coordinates coordinates) {

        if (coordinates.row() >= 0 && coordinates.row() < gameMap.getRow() && coordinates.column() >= 0 && coordinates.column() < gameMap.getColumn()) {
            return;
        }
        throw new IllegalArgumentException(coordinates + " is out of bounds");
    }


    public static List<Coordinates> getNeighbours(GameMap gameMap, Coordinates exploringCell) {
        List<Coordinates> neighbours = new ArrayList<>();
        for (Coordinates shift : COORDINATES_SHIFT) {
            Coordinates neighbour = new Coordinates(exploringCell.row() + shift.row(), exploringCell.column() + shift.column());
            if (isInsideMap(gameMap, neighbour)) {
                neighbours.add(neighbour);
            }

        }
        return neighbours;
    }


    public static void makeMove(GameMap gameMap, Coordinates currentPosition, Coordinates nextPosition, Entity entity) {
        gameMap.removeEntity(currentPosition);
        gameMap.setUpEntity(nextPosition, entity);

    }

    public static int calculateRestEntity(GameMap gameMap, Class<? extends Entity> targetType) {
        Map<Coordinates, Entity> entities = gameMap.getEntities();
        int rest = 0;
        for (Map.Entry<Coordinates, Entity> entry : entities.entrySet()) {
            Entity entity = entry.getValue();
            if (targetType.isInstance(entity)) {
                rest++;
            }
        }
        return rest;

    }

    public static boolean isLessMinAmountGrass(GameMap gameMap) {
        int restGrass = calculateRestEntity(gameMap, Grass.class);
        return restGrass <= SimulationSettings.MIN_AMOUNT_GRASS;
    }

    public static boolean isLessMinAmountRabbits(GameMap gameMap) {
        int restRabbits = calculateRestEntity(gameMap, Rabbit.class);
        return restRabbits <= SimulationSettings.MIN_AMOUNT_RABBITS;
    }

    public static int calculateMaxAmountRabbits(GameMap gameMap) {
        return (int) (gameMap.getRow() * gameMap.getColumn() * SimulationSettings.MAX_RABBITS_DENSITY);

    }

    public static int calculateMaxAmountFoxes(GameMap gameMap) {
        return (int) (gameMap.getRow() * gameMap.getColumn() * SimulationSettings.MAX_FOXES_DENSITY);
    }

    public static int calculateMaxAmountGrass(GameMap gameMap) {
        return (int) (gameMap.getRow() * gameMap.getColumn() * SimulationSettings.MAX_GRASS_DENSITY);
    }

    public static int calculateMaxAmountRocks(GameMap gameMap) {
        return (int) (gameMap.getRow() * gameMap.getColumn() * SimulationSettings.MAX_ROCKS_DENSITY);
    }

    public static int calculateMaxAmountTrees(GameMap gameMap) {
        return (int) (gameMap.getRow() * gameMap.getColumn() * SimulationSettings.MAX_TREES_DENSITY);
    }

    private static final List<Coordinates> COORDINATES_SHIFT =
            List.of(new Coordinates(0, +1),

                    new Coordinates(0, -1),

                    new Coordinates(+1, 0),

                    new Coordinates(-1, 0),

                    new Coordinates(+1, +1),

                    new Coordinates(+1, -1),

                    new Coordinates(-1, +1),

                    new Coordinates(-1, -1));

    private static boolean isInsideMap(GameMap gameMap, Coordinates neighbour) {
        return neighbour.row() >= 0 && neighbour.row() < gameMap.getRow() && neighbour.column() >= 0 && neighbour.column() < gameMap.getColumn();
    }

}
