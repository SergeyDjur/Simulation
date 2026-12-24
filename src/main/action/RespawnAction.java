package main.action;

import main.Coordinates;
import main.entity.Entity;
import main.gamemap.GameMap;
import main.utils.GameMapUtils;


import java.util.function.Function;

public class RespawnAction extends BaseSpawnAction implements Action {
    private final Class<? extends Entity> entity;
    private final double density;
    private final int minNumber;


    public RespawnAction(Function<Coordinates, Entity> entityCreator, Class<? extends Entity> entity, double density, int minNumber) {
        super(entityCreator);
        this.entity = entity;
        this.density = density;
        this.minNumber = minNumber;
    }

    @Override
    public void execute(GameMap gameMap) {
        int rest = GameMapUtils.countEntities(gameMap, entity);
        int maxNumber = GameMapUtils.calculateMaxEntityNumber(gameMap, density);
        int respawn = maxNumber - rest;
        if (rest <= minNumber) {
            spawnEntities(gameMap, respawn);
        }
    }
}
