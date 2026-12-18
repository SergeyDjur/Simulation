package main;

import main.factory.EntityFactory;
import main.factory.GameMapFactory;
import main.gamemap.GameMap;
import main.renderer.SpriteProvider;
import main.renderer.GameMapConsoleRenderer;

public class MainWithoutThreads {
    public static void main(String[] args) {
        GameMapFactory gameMapFactory = new GameMapFactory();
        GameMap gameMap = gameMapFactory.create(15, 15);
        EntityFactory entityFactory = new EntityFactory();
        SpriteProvider entityRenderer = new SpriteProvider();
        GameMapConsoleRenderer gameMapConsoleRenderer = new GameMapConsoleRenderer();
        Simulation simulation = new Simulation(gameMap, entityFactory, entityRenderer, gameMapConsoleRenderer);
        simulation.startSimulation();
    }

}
