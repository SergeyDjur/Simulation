package main;

import main.factory.EntityFactory;
import main.factory.GameMapFactory;
import main.gameMap.GameMap;
import main.renderer.EntityRenderer;
import main.renderer.GameMapConsoleRenderer;
import main.threads.SimulationRunner;
import main.threads.UserInputThread;

public class MainWithThreads {


    public static void main(String[] args) {

        GameMapFactory gameMapFactory = new GameMapFactory();
        GameMap gameMap = gameMapFactory.create(15, 15);
        EntityFactory entityFactory = new EntityFactory();
        EntityRenderer entityRenderer = new EntityRenderer();
        GameMapConsoleRenderer gameMapConsoleRenderer = new GameMapConsoleRenderer();
        Simulation simulation = new Simulation(gameMap, entityFactory, entityRenderer, gameMapConsoleRenderer);
        SimulationController simulationController = new SimulationController(simulation);

        UserInput userInput = new UserInput(simulationController);

        SimulationRunner simulationRunner = new SimulationRunner(simulation);

        UserInputThread userInputThread = new UserInputThread(userInput);

        userInputThread.start();
        simulationRunner.start();


    }
}
