package main.entity;

import main.Coordinates;

public class Fox extends Predator {

    private static final int FOX_SPEED = 2;
    private static final int FOX_POWER_ATTACK = 25;

    public Fox(Coordinates coordinates) {
        super(coordinates, FOX_SPEED, FOX_POWER_ATTACK);
    }
}
