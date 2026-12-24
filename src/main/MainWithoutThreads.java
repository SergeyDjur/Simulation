package main;

import main.gamemap.GameMap;
import main.renderer.EmojiSpriteProvider;
import main.renderer.GameMapConsoleRenderer;
import main.renderer.Renderer;
import main.renderer.SpriteProvider;

public class MainWithoutThreads {
    public static void main(String[] args) {

        GameMap gameMap = new GameMap(15, 15);
        SpriteProvider spriteProvider = new EmojiSpriteProvider();
        Renderer renderer = new GameMapConsoleRenderer(spriteProvider);
        Simulation simulation = new Simulation(gameMap, renderer);
        simulation.startSimulation();
    }

}
