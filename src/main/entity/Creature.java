package main.entity;

import main.utils.BfsPathFinder;
import main.Coordinates;
import main.gamemap.GameMap;

import java.util.List;
import java.util.Optional;

public abstract class Creature extends Entity {
    private Coordinates coordinates;
    protected final Class<? extends Entity> food;
    protected final int speed;
    protected int health = 100;
    public static final int MIN_HEALTH = 0;

    public Creature(Coordinates coordinates, Class<? extends Entity> food, int speed) {
        this.coordinates = coordinates;
        this.food = food;
        this.speed = speed;
    }

    public void makeMove(GameMap gameMap) {
        List<Coordinates> path = BfsPathFinder.find(gameMap, this.coordinates, food);

        if (path.isEmpty()) {
            return;
        }

        int stepCount = Math.min(this.speed, path.size());

        for (int i = 0; i < stepCount; i++) {
            Coordinates nextPosition = path.get(i);


            if (!gameMap.isCoordinateEmpty(nextPosition)) {
                interact(gameMap, nextPosition);

            }


            if (gameMap.isCoordinateEmpty(nextPosition)) {
                gameMap.removeEntity(coordinates);
                gameMap.addEntity(nextPosition, this);
                this.coordinates = nextPosition;
            }

        }

    }

    protected boolean isTarget(Entity target) {
        return food.isInstance(target);
    }


    public Coordinates getCoordinates() {
        return coordinates;
    }

    public int getHealth() {
        return health;
    }

    public boolean isDead(int hp) {
        return hp <= MIN_HEALTH;
    }

    protected void takeDamage(int damage) {
        this.health = Math.max(this.health - damage, MIN_HEALTH);
    }

    protected void increaseHP() {
        this.health++;
    }


    protected abstract void interact(GameMap gameMap, Coordinates targetPosition);


}
