package main.renderer;

import main.Coordinates;
import main.entity.Entity;
import main.gameMap.GameMap;
import main.utils.EntityEmoji;

public class GameMapConsoleRenderer {
    public void render(GameMap gameMap, EntityRenderer entityRenderer) {
        for (int rowValue = 0; rowValue < gameMap.getRow(); rowValue++) {
            StringBuilder line = new StringBuilder();
            for (int columnValue = 0; columnValue < gameMap.getColumn(); columnValue++) {
                Coordinates gameMapPosition = new Coordinates(rowValue, columnValue);
                Entity entity = gameMap.getEntityAtCoordinate(gameMapPosition);
                if (gameMap.isCoordinateEmpty(gameMapPosition)) {
                    line.append(EntityEmoji.emptySpaceEmoji);
                } else {
                    line.append(entityRenderer.render(entity));
                }
            }
            System.out.println(line);
        }
    }
}
