package main;

import main.gamemap.GameMap;
import main.renderer.ConsoleSpriteProvider;
import main.renderer.GameMapConsoleRenderer;
import main.renderer.Renderer;
import main.renderer.SpriteProvider;

public class MainWithThreads {

    public static void main(String[] args) {
        try {

            GameMap gameMap = new GameMap(15, 15);
            SpriteProvider spriteProvider = new ConsoleSpriteProvider();
            Renderer renderer = new GameMapConsoleRenderer(spriteProvider);
            Simulation simulation = new Simulation(gameMap, renderer);

            SimulationController simulationController = new SimulationController(simulation);
            UserMenu userMenu = new UserMenu(simulationController);

            Runnable userInputTask = userMenu::readCommand;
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
