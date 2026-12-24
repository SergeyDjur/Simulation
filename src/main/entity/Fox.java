package main.entity;

import main.Coordinates;

public class Fox extends Predator {

    private static final int SPEED = 2;
    private static final int POWER_ATTACK = 25;

    public Fox(Coordinates coordinates) {
        super(coordinates, SPEED, POWER_ATTACK);
    }
}
