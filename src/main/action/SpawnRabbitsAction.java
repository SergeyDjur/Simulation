package main.action;

import main.Coordinates;
import main.entity.Entity;
import main.entity.Rabbit;
import main.factory.EntityFactory;
import main.gameMap.GameMap;
import main.utils.EntityType;
import main.utils.GameMapUtils;
import main.utils.RandomCoordinatesGenerator;
import main.utils.SimulationSettings;

public class SpawnRabbitsAction implements Action {

    @Override
    public void execute(GameMap gameMap, EntityFactory entityFactory) {
        int maxAmountRabbits = GameMapUtils.calculateMaxAmountEntity(gameMap, SimulationSettings.MAX_RABBITS_DENSITY);
        int restRabbits = GameMapUtils.calculateRestEntity(gameMap, Rabbit.class);
        int missingRabbits = maxAmountRabbits - restRabbits;
        for (int spawned = 0; spawned < missingRabbits; spawned++) {
            Coordinates rabbitPosition = RandomCoordinatesGenerator.generate(gameMap);
            Entity rabbit = entityFactory.create(EntityType.RABBIT, rabbitPosition);
            gameMap.setUpEntity(rabbitPosition, rabbit);
        }
    }

}
