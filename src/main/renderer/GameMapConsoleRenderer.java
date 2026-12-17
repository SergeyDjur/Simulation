package main.renderer;

import main.Coordinates;
import main.entity.Entity;
import main.gamemap.GameMap;
import main.utils.EntityEmoji;

public class GameMapConsoleRenderer {
    public void render(GameMap gameMap, EntityRenderer entityRenderer) {
        for (int rowValue = 0; rowValue < gameMap.getWidth(); rowValue++) {
            StringBuilder line = new StringBuilder();
            for (int columnValue = 0; columnValue < gameMap.getHeight(); columnValue++) {
                Coordinates gameMapPosition = new Coordinates(rowValue, columnValue);
                Entity entity = gameMap.getEntity(gameMapPosition);
                if (gameMap.isCoordinateEmpty(gameMapPosition)) {
                    line.append(EntityEmoji.EMPTY_SPACE_EMOJI);
                } else {
                    line.append(entityRenderer.render(entity));
                }
            }
            System.out.println(line);
        }
    }
}
