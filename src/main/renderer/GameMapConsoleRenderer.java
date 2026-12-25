package main.renderer;

import main.Coordinates;
import main.gamemap.GameMap;

public class GameMapConsoleRenderer implements Renderer {
    private static final String EMPTY_SPACE_EMOJI = "\uD83D\uDFEB";
    private final SpriteProvider spriteProvider;

    public GameMapConsoleRenderer(SpriteProvider spriteProvider) {
        this.spriteProvider = spriteProvider;
    }

    @Override
    public void render(GameMap gameMap) {
        for (int row = 0; row < gameMap.getWidth(); row++) {
            StringBuilder line = new StringBuilder();
            for (int column = 0; column < gameMap.getHeight(); column++) {

                Coordinates coordinates = new Coordinates(row, column);
                String sprite = gameMap.getEntity(coordinates)
                        .map(spriteProvider::get)
                        .orElse(EMPTY_SPACE_EMOJI);
                line.append(sprite);
            }
            System.out.println(line);
        }
    }
}
