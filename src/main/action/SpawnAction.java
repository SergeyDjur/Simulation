package main.action;

import main.Coordinates;
import main.entity.Entity;
import main.gamemap.GameMap;
import main.utils.GameMapUtils;

import java.util.function.Function;

public class SpawnAction extends BaseSpawnAction {
    private final double density;

    public SpawnAction(Function<Coordinates, Entity> entityCreator, double density) {
        super(entityCreator);
        this.density = density;
    }

    @Override
    public void execute(GameMap gameMap) {
        int number = GameMapUtils.calculateMaxEntityNumber(gameMap, density);
        spawnEntities(gameMap, number);
    }
}
