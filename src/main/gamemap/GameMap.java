package main.gamemap;

import main.Coordinates;
import main.entity.Entity;
import main.utils.GameMapUtils;

import java.util.*;

public class GameMap {
    private final int width;
    private final int height;
    private final Map<Coordinates, Entity> entities = new HashMap<>();

    public GameMap(int row, int column) {
        this.width = row;
        this.height = column;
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

    public Entity getEntity(Coordinates coordinates) {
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


    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
