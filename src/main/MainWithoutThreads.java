package main;

import main.factory.EntityFactory;
import main.gamemap.GameMap;
import main.renderer.ConsoleSpriteProvider;
import main.renderer.GameMapConsoleRenderer;
import main.renderer.Renderer;
import main.renderer.SpriteProvider;

public class MainWithoutThreads {
    public static void main(String[] args) {

        GameMap gameMap = new GameMap(15,15);
        EntityFactory entityFactory = new EntityFactory();
        SpriteProvider spriteProvider = new ConsoleSpriteProvider();
        Renderer render = new GameMapConsoleRenderer(spriteProvider);
        Simulation simulation = new Simulation(gameMap, entityFactory, render);
        simulation.startSimulation();
    }

}
