package main.action;

import main.Coordinates;
import main.entity.Entity;
import main.factory.EntityFactory;
import main.gameMap.GameMap;
import main.utils.EntityType;
import main.utils.GameMapUtils;
import main.utils.RandomCoordinatesGenerator;
import main.utils.SimulationSettings;

public class SpawnRocksAction implements Action {

    @Override
    public void execute(GameMap gameMap, EntityFactory entityFactory) {
        int maxAmountRocks = GameMapUtils.calculateMaxAmountEntity(gameMap, SimulationSettings.MAX_ROCKS_DENSITY);

        for (int placed = 0; placed < maxAmountRocks; placed++) {
            Coordinates rockPosition = RandomCoordinatesGenerator.generate(gameMap);
            Entity rock = entityFactory.create(EntityType.ROCK, rockPosition);
            gameMap.setUpEntity(rockPosition, rock);
        }
    }


}
