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

public class RespawnRabbitsAction implements Action {
    @Override
    public void execute(GameMap gameMap, EntityFactory entityFactory) {
        int maxAmountRabbits = GameMapUtils.calculateMaxAmountEntity(gameMap, SimulationSettings.MAX_RABBITS_DENSITY);
        int restRabbits = GameMapUtils.calculateRestEntity(gameMap, Rabbit.class);
        int missingRabbits = maxAmountRabbits - restRabbits;

        if (GameMapUtils.isLessMinAmountEntity(gameMap, Rabbit.class, SimulationSettings.MIN_AMOUNT_RABBITS)) {
            for (int respawned = 0; respawned < missingRabbits; respawned++) {
                Coordinates rabbitPosition = RandomCoordinatesGenerator.generate(gameMap);
                Entity rabbit = entityFactory.create(EntityType.RABBIT, rabbitPosition);
                gameMap.setUpEntity(rabbitPosition, rabbit);
            }
        }
    }
}
