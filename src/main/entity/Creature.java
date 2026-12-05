package main.entity;

import main.utils.BFSPathFinder;
import main.Coordinates;
import main.gameMap.GameMap;
import main.utils.EntitySettings;
import main.utils.GameMapUtils;

import java.util.List;

public abstract class Creature extends Entity {
    private Coordinates coordinates;
    protected final Class<? extends Entity> food;
    protected final int speed;
    protected int HP;

    public Creature(Coordinates coordinates, Class<? extends Entity> food, int speed) {
        this.coordinates = coordinates;
        this.food = food;
        this.speed = speed;
        this.HP = EntitySettings.HEALTH;
    }

    public void makeMove(GameMap gameMap) {
        List<Coordinates> path = BFSPathFinder.findPath(gameMap, this.coordinates, food);
        if (!isPositionValid(gameMap)) {
            return;
        }

        if (path.isEmpty()) {
            return;
        }
        System.out.println(this.HP);

        int amountSteps = Math.min(this.speed, path.size());
        for (int i = 0; i < amountSteps; i++) {
            Coordinates nextPosition = path.get(i);
            if (gameMap.isCoordinateEmpty(nextPosition)) {
                GameMapUtils.makeMove(gameMap, this.coordinates, nextPosition, this);
                this.coordinates = nextPosition;
            } else {
                interact(gameMap, this.coordinates, nextPosition);
            }
        }


    }

    public Coordinates getCoordinates() {
        return coordinates;
    }

    public int getHP() {
        return HP;
    }

    protected void takeDamage(int powerAttack) {
        if (this.HP >= EntitySettings.MIN_HEALTH) {
            this.HP = this.HP - powerAttack;
        }
    }

    protected void increaseHP() {
        if (this.HP < EntitySettings.HEALTH) {
            this.HP++;
        }
    }

    protected abstract void interact(GameMap gameMap, Coordinates currentPosition, Coordinates targetPosition);

    private boolean isPositionValid(GameMap gameMap) {
        return gameMap.getEntityAtCoordinate(this.coordinates) == this;
    }


}
