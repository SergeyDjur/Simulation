package main.entity;

import main.Coordinates;
import main.gameMap.GameMap;
import main.utils.EntitySettings;

public class Fox extends Predator {


    public Fox(Coordinates coordinates) {
        super(coordinates, EntitySettings.FOX_SPEED, EntitySettings.FOX_POWER_ATTACK);
    }

    @Override
    protected void interact(GameMap gameMap, Coordinates currentPosition, Coordinates targetPosition) {

        Entity entityTarget = gameMap.getEntityAtCoordinate(targetPosition);
        if (entityTarget instanceof Creature target) {
            if (food.isInstance(target)) {
                target.takeDamage(powerAttack);
            }
        }


    }

}
