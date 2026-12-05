package main.action;

import main.Coordinates;
import main.entity.Entity;
import main.factory.EntityFactory;
import main.gameMap.GameMap;
import main.utils.EntityType;
import main.utils.GameMapUtils;
import main.utils.RandomCoordinatesGenerator;
import main.utils.SimulationSettings;

public class SpawnTreesAction implements Action {
    @Override
    public void execute(GameMap gameMap, EntityFactory entityFactory) {
        int maxAmountTrees = GameMapUtils.calculateMaxAmountEntity(gameMap, SimulationSettings.MAX_TREES_DENSITY);

        for (int placed = 0; placed < maxAmountTrees; placed++) {
            Coordinates treePosition = RandomCoordinatesGenerator.generate(gameMap);
            Entity tree = entityFactory.create(EntityType.TREE, treePosition);
            gameMap.setUpEntity(treePosition, tree);
        }
    }


}
