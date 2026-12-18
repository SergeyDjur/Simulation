package main.renderer;

import main.entity.*;
import main.utils.EntityEmoji;

public class EntityRenderer {
    public String render(Entity entity) {
        if (entity instanceof Rabbit) {
            return EntityEmoji.RABBIT_EMOJI;
        }
        if (entity instanceof Fox) {
            return EntityEmoji.FOX_EMOJI;
        }
        if (entity instanceof Grass) {
            return EntityEmoji.GRASS_EMOJI;
        }
        if (entity instanceof Rock) {
            return EntityEmoji.ROCK_EMOJI;
        }
        if (entity instanceof Tree) {
            return EntityEmoji.TREE_EMOJI;
        }
        return EntityEmoji.EMPTY_SPACE_EMOJI;
    }
}
