package main.entity;

import main.Coordinates;

public class Rabbit extends Herbivore {

    private static final int RABBIT_SPEED = 3;

    public Rabbit(Coordinates coordinates) {

        super(coordinates, RABBIT_SPEED);
    }

}
