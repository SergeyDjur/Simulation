package main.renderer;

import main.entity.*;

public class ConsoleSpriteProvider implements SpriteProvider {
    private static final String RABBIT_EMOJI = "\uD83D\uDC07";
    private static final String FOX_EMOJI = "\uD83E\uDD8A";
    private static final String GRASS_EMOJI = "\uD83C\uDF3F";
    private static final String ROCK_EMOJI = "⛰\uFE0F";
    private static final String TREE_EMOJI = "\uD83C\uDF33";

    @Override
    public String get(Entity entity) {
        if (entity instanceof Rabbit) {
            return RABBIT_EMOJI;
        }
        if (entity instanceof Fox) {
            return FOX_EMOJI;
        }
        if (entity instanceof Grass) {
            return GRASS_EMOJI;
        }
        if (entity instanceof Rock) {
            return ROCK_EMOJI;
        }
        if (entity instanceof Tree) {
            return TREE_EMOJI;
        }
        throw new IllegalArgumentException("entity emoji not found");
    }

}
