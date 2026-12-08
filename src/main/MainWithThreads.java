package main;

import main.factory.EntityFactory;
import main.factory.GameMapFactory;
import main.gameMap.GameMap;
import main.renderer.EntityRenderer;
import main.renderer.GameMapConsoleRenderer;
import main.threads.UserInputThread;

public class Main {


    public static void main(String[] args) {

        GameMapFactory gameMapFactory = new GameMapFactory();
        GameMap gameMap = gameMapFactory.create(15, 15);
        EntityFactory entityFactory = new EntityFactory();
        EntityRenderer entityRenderer = new EntityRenderer();
        GameMapConsoleRenderer gameMapConsoleRenderer = new GameMapConsoleRenderer();
        Simulation simulation = new Simulation(gameMap, entityFactory, entityRenderer, gameMapConsoleRenderer);
        GameController gameController = new GameController(simulation);
        UserInputThread userInputThread = new UserInputThread(gameController);
        // SimulationThread simulationThread = new SimulationThread(simulation);
        userInputThread.start();
        // simulationThread.start();


    }
}
