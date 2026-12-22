package main.entity;

import main.utils.BfsPathFinder;
import main.Coordinates;
import main.gamemap.GameMap;
import main.utils.EntitySettings;
import main.utils.GameMapUtils;

import java.util.List;

public abstract class Creature extends Entity {
    private Coordinates coordinates;
    protected final Class<? extends Entity> food;
    protected final int speed;
    protected int hp;

    public Creature(Coordinates coordinates, Class<? extends Entity> food, int speed) {
        this.coordinates = coordinates;
        this.food = food;
        this.speed = speed;
        this.hp = EntitySettings.HEALTH;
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
                interact(gameMap, this.coordinates, nextPosition);
            }
            if (gameMap.isCoordinateEmpty(nextPosition)) {
                GameMapUtils.makeMove(gameMap, this.coordinates, nextPosition, this);
                this.coordinates = nextPosition;
            }
        }

    }

    public Coordinates getCoordinates() {
        return coordinates;
    }

    public int getHp() {
        return hp;
    }

    public boolean isDead(int hp) {
        return hp <= EntitySettings.MIN_HEALTH;
    }

    protected void takeDamage(int damage) {
        this.hp = Math.max(this.hp - damage, EntitySettings.MIN_HEALTH);
    }

    protected void increaseHP() {
        if (this.hp < EntitySettings.HEALTH) {
            this.hp++;
        }
    }

    protected abstract void interact(GameMap gameMap, Coordinates currentPosition, Coordinates targetPosition);

}
