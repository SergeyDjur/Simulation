package main.action;

import main.Coordinates;
import main.entity.Entity;
import main.factory.EntityFactory;
import main.gameMap.GameMap;
import main.utils.EntityType;
import main.utils.GameMapUtils;
import main.utils.RandomCoordinatesGenerator;
import main.utils.SimulationSettings;

public class SpawnFoxesAction implements Action {
    @Override
    public void execute(GameMap gameMap, EntityFactory entityFactory) {
        int maxAmountFoxes = GameMapUtils.calculateMaxAmountEntity(gameMap, SimulationSettings.MAX_FOXES_DENSITY);

        for (int placed = 0; placed < maxAmountFoxes; placed++) {
            Coordinates foxPosition = RandomCoordinatesGenerator.generate(gameMap);
            Entity fox = entityFactory.create(EntityType.FOX, foxPosition);
            gameMap.setUpEntity(foxPosition, fox);
        }
    }


}
