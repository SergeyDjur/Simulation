package main.action;

import main.Coordinates;
import main.entity.Creature;
import main.entity.Entity;
import main.gamemap.GameMap;

import java.util.Map;

public class MoveAllCreaturesAction implements Action {
    @Override
    public void execute(GameMap gameMap) {
        Map<Coordinates, Entity> entities = gameMap.getEntities();

        for (Map.Entry<Coordinates, Entity> entityEntry : entities.entrySet()) {

            Entity entity = entityEntry.getValue();
            if (entity instanceof Creature creature) {
                creature.makeMove(gameMap);
            }

        }
    }
}
