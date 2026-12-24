package main.renderer;

import main.Coordinates;
import main.entity.Entity;
import main.gamemap.GameMap;

public class GameMapConsoleRenderer implements Renderer {
    private static final String EMPTY_SPACE_EMOJI = "\uD83D\uDFEB";
    private final SpriteProvider spriteProvider;

    public GameMapConsoleRenderer(SpriteProvider spriteProvider) {
        this.spriteProvider = spriteProvider;
    }

    @Override
    public void render(GameMap gameMap) {
        for (int i = 0; i < gameMap.getWidth(); i++) {
            StringBuilder line = new StringBuilder();
            for (int j = 0; j < gameMap.getHeight(); j++) {
                Coordinates gameMapPosition = new Coordinates(j, j);
                Entity entity = gameMap.getEntity(gameMapPosition);
                if (gameMap.isCoordinateEmpty(gameMapPosition)) {
                    line.append(EMPTY_SPACE_EMOJI);
                } else {
                    line.append(spriteProvider.get(entity));
                }
            }
            System.out.println(line);
        }
    }
}
