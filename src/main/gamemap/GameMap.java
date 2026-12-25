package main.gamemap;

import main.Coordinates;
import main.entity.Entity;

import java.util.*;

public class GameMap {
    private final int width;
    private final int height;
    private final Map<Coordinates, Entity> entities = new HashMap<>();

    public GameMap(int row, int column) {
        this.width = row;
        this.height = column;
        if (row < 0 || column < 0) {
            throw new IllegalArgumentException("row value or column value must be more than zero");
        }
    }

    public void addEntity(Coordinates coordinates, Entity entity) {
        validate(coordinates);
        if (isCoordinateEmpty(coordinates)) {
            entities.put(coordinates, entity);

        }
    }

    public boolean isCoordinateEmpty(Coordinates coordinates) {
        validate(coordinates);
        return !entities.containsKey(coordinates);
    }

    public Optional<Entity>  getEntity(Coordinates coordinates) {
        validate(coordinates);
        Entity entity = entities.get(coordinates);
        return Optional.ofNullable(entity);
    }

    public void removeEntity(Coordinates coordinates) {
        validate(coordinates);
        entities.remove(coordinates);
    }

    public Map<Coordinates, Entity> getEntities() {
        return new HashMap<>(entities);
    }


    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    private void validate(Coordinates coordinates) {

        if (coordinates.row() >= 0 && coordinates.row() < this.width && coordinates.column() >= 0 && coordinates.column() < this.height) {
            return;
        }
        throw new IllegalArgumentException(coordinates + " is out of bounds");
    }
}
