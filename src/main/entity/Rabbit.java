package main.entity;

import main.Coordinates;

import main.utils.EntitySettings;

public class Rabbit extends Herbivore {

    public Rabbit(Coordinates coordinates) {
        super(coordinates, EntitySettings.RABBIT_SPEED);
    }



}
