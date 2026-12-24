package main.action;

import main.Coordinates;
import main.entity.Entity;
import main.gamemap.GameMap;
import main.utils.GameMapUtils;

import java.util.function.Function;

public abstract class BaseSpawnAction implements Action {
    private final Function<Coordinates, Entity> entityCreator;

    protected BaseSpawnAction(Function<Coordinates, Entity> entityCreator) {
        this.entityCreator = entityCreator;

    }

    protected void spawnEntities(GameMap gameMap, int count) {

        for (int i = 0; i < count; i++) {
            Coordinates c = GameMapUtils.generate(gameMap);
            Entity entity = entityCreator.apply(c);
            gameMap.addEntity(c, entity);
        }
    }


}
