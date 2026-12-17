package main.action;

import main.factory.EntityFactory;
import main.gamemap.GameMap;

public interface Action {
    void execute(GameMap gameMap, EntityFactory entityFactory);
}
