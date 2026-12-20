package main.entity;

import main.Coordinates;
import main.utils.EntitySettings;

public class Fox extends Predator {

    public Fox(Coordinates coordinates) {
        super(coordinates, EntitySettings.FOX_SPEED, EntitySettings.FOX_POWER_ATTACK);
    }
}
