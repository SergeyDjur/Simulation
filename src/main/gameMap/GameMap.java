package main.gameMap;

import main.Coordinates;
import main.entity.Entity;
import main.utils.GameMapUtils;

import java.util.*;

public class GameMap {
    private final int row;
    private final int column;
    private final Map<Coordinates, Entity> entities = new HashMap<>();

    public GameMap(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public void setUpEntity(Coordinates coordinates, Entity entity) {
        GameMapUtils.validate(this, coordinates);
        if (isCoordinateEmpty(coordinates)) {
            entities.put(coordinates, entity);

        }
    }

    public boolean isCoordinateEmpty(Coordinates coordinates) {
        GameMapUtils.validate(this, coordinates);
        return !entities.containsKey(coordinates);
    }

    public Entity getEntityAtCoordinate(Coordinates coordinates) {
        GameMapUtils.validate(this, coordinates);
        return entities.get(coordinates);
    }

    public void removeEntity(Coordinates coordinates) {
        GameMapUtils.validate(this, coordinates);
        entities.remove(coordinates);
    }

    public Map<Coordinates, Entity> getEntities() {
        return new HashMap<>(entities);
    }


    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }
}
