package main.entity;

import main.Coordinates;
import main.gamemap.GameMap;

public abstract class Herbivore extends Creature {
    protected static final Class<? extends Entity> FOOD = Grass.class;

    public Herbivore(Coordinates coordinates, int speed) {
        super(coordinates, FOOD, speed);
    }


    @Override
    protected void interact(GameMap gameMap, Coordinates targetPosition) {
        Entity target = gameMap.getEntity(targetPosition);

        if (isTarget(target)) {
            gameMap.removeEntity(targetPosition);
            increaseHP();
        }

    }


}
