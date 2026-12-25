package main.entity;

import main.Coordinates;
import main.gamemap.GameMap;

import java.util.Optional;

public abstract class Herbivore extends Creature {
    protected static final Class<? extends Entity> FOOD = Grass.class;

    public Herbivore(Coordinates coordinates, int speed) {
        super(coordinates, FOOD, speed);
    }


    @Override
    protected void interact(GameMap gameMap, Coordinates targetPosition) {
        gameMap.getEntity(targetPosition)
                .filter(this::isTarget)
                .ifPresent(entity -> {
                    gameMap.removeEntity(targetPosition);
                    increaseHP();
                });


    }


}
