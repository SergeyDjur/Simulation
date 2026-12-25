package main.entity;

import main.Coordinates;
import main.gamemap.GameMap;

import java.util.Optional;

public abstract class Predator extends Creature {
    protected static final Class<? extends Entity> FOOD = Herbivore.class;
    protected final int powerAttack;

    public Predator(Coordinates coordinates, int speed, int powerAttack) {
        super(coordinates, FOOD, speed);
        this.powerAttack = powerAttack;
    }


    @Override
    protected void interact(GameMap gameMap, Coordinates targetPosition) {

        gameMap.getEntity(targetPosition)
                .filter(Creature.class::isInstance)
                .map(Creature.class::cast)
                .filter(this::isTarget)
                .ifPresent(target -> target.takeDamage(powerAttack));
    }


}
