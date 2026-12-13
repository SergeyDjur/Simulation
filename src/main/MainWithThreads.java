package main;

import main.factory.EntityFactory;
import main.factory.GameMapFactory;
import main.gameMap.GameMap;
import main.renderer.EntityRenderer;
import main.renderer.GameMapConsoleRenderer;

public class MainWithThreads {

    public static void main(String[] args) {
        try {
            GameMapFactory gameMapFactory = new GameMapFactory();
            GameMap gameMap = gameMapFactory.create(15, 15);
            EntityFactory entityFactory = new EntityFactory();
            EntityRenderer entityRenderer = new EntityRenderer();
            GameMapConsoleRenderer gameMapConsoleRenderer = new GameMapConsoleRenderer();
            Simulation simulation = new Simulation(gameMap, entityFactory, entityRenderer, gameMapConsoleRenderer);

            SimulationController simulationController = new SimulationController(simulation);
            UserMenu userMenu = new UserMenu();
            UserInput userInput = new UserInput(simulationController,userMenu);

            Runnable userInputTask = userInput::readCommand;
            Runnable simulationControllerTask = simulationController::cycle;
            Thread userInputThread = new Thread(userInputTask);
            Thread simulationControllerThread = new Thread(simulationControllerTask);
            userInputThread.start();
            simulationControllerThread.start();
            userInputThread.join();
            simulationControllerThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
    }
}
