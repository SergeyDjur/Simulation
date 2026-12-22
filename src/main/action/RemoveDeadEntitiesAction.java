package main.action;

import main.Coordinates;
import main.entity.Creature;
import main.entity.Entity;
import main.factory.EntityFactory;
import main.gamemap.GameMap;
import main.utils.EntitySettings;

import java.util.Map;

public class RemoveDeadEntitiesAction implements Action {
    @Override
    public void execute(GameMap gameMap) {
        Map<Coordinates, Entity> allEntities = gameMap.getEntities();
        for (Map.Entry<Coordinates, Entity> entry : allEntities.entrySet()) {
            Entity entity = entry.getValue();
            if (entity instanceof Creature creature) {
                int hp = creature.getHp();
                if (creature.isDead(hp)) {
                    gameMap.removeEntity(creature.getCoordinates());
                }
            }
        }
    }
}
