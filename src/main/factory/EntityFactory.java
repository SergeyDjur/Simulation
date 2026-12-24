package main.factory;

import main.Coordinates;
import main.entity.*;

public class EntityFactory {
    public Entity create(Class<? extends Entity> entity, Coordinates c) {

        if (entity.equals(Rabbit.class)) {
            return new Rabbit(c);
        } else if (entity.equals(Fox.class)) {
            return new Fox(c);
        } else if (entity.equals(Grass.class)) {
            return new Grass();
        } else if (entity.equals(Rock.class)) {
            return new Rock();
        } else if (entity.equals(Tree.class)) {
            return new Tree();
        } else {
            throw new IllegalArgumentException("entity not found");
        }


    }
}


