package main.action;

import main.Coordinates;
import main.entity.Entity;
import main.entity.Grass;
import main.factory.EntityFactory;
import main.gameMap.GameMap;
import main.utils.EntityType;
import main.utils.GameMapUtils;
import main.utils.RandomCoordinatesGenerator;
import main.utils.SimulationSettings;

public class SpawnGrassAction implements Action {
    @Override
    public void execute(GameMap gameMap, EntityFactory entityFactory) {
        int maxAmountGrass = GameMapUtils.calculateMaxAmountEntity(gameMap, SimulationSettings.MAX_GRASS_DENSITY);
        int restGrass = GameMapUtils.calculateRestEntity(gameMap, Grass.class);
        int missingGrass = maxAmountGrass - restGrass;
        for (int spawned = 0; spawned < missingGrass; spawned++) {
            Coordinates grassPosition = RandomCoordinatesGenerator.generate(gameMap);
            Entity grass = entityFactory.create(EntityType.GRASS, grassPosition);
            gameMap.setUpEntity(grassPosition, grass);
        }
    }

}
