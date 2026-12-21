package main;

import main.factory.EntityFactory;
import main.factory.GameMapFactory;
import main.gamemap.GameMap;
import main.renderer.ConsoleSpriteProvider;
import main.renderer.GameMapConsoleRenderer;
import main.renderer.SpriteProvider;

public class MainWithoutThreads {
    public static void main(String[] args) {
        GameMapFactory gameMapFactory = new GameMapFactory();
        GameMap gameMap = gameMapFactory.create(15, 15);
        EntityFactory entityFactory = new EntityFactory();
        SpriteProvider spriteProvider = new ConsoleSpriteProvider();
        GameMapConsoleRenderer gameMapConsoleRenderer = new GameMapConsoleRenderer(spriteProvider);
        Simulation simulation = new Simulation(gameMap, entityFactory, gameMapConsoleRenderer);
        simulation.startSimulation();
    }

}
