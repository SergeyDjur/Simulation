package main.entity;

import main.Coordinates;
import main.gamemap.GameMap;

public abstract class Predator extends Creature {
    protected static final Class<? extends Entity> FOOD = Herbivore.class;
    protected final int powerAttack;

    public Predator(Coordinates coordinates, int speed, int powerAttack) {
        super(coordinates, FOOD, speed);
        this.powerAttack = powerAttack;
    }

    @Override
    protected void interact(GameMap gameMap, Coordinates currentPosition, Coordinates targetPosition) {

        Entity entity = gameMap.getEntity(targetPosition);
        if (entity instanceof Creature target) {
            if (food.isInstance(target)) {
                target.takeDamage(powerAttack);
            }
        }
    }
}
