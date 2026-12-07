package main;

import main.action.*;
import main.action.Action;
import main.factory.EntityFactory;
import main.gameMap.GameMap;
import main.renderer.EntityRenderer;
import main.renderer.GameMapConsoleRenderer;
import main.utils.SimulationSettings;

import java.util.List;

public class Simulation implements SimulationControls, SimulationRunner {

    private final GameMap gameMap;
    private final EntityFactory entityFactory;
    private final EntityRenderer entityRenderer;
    private final GameMapConsoleRenderer gameMapConsoleRenderer;
    private volatile boolean isNextTurn = false;
    private volatile boolean isEndlessLoop = false;
    private volatile boolean isQuit = false;
    private int turnsAmount = 0;
    private boolean isRunning = false;
    private final List<Action> initActions;
    private final List<Action> turnActions = List.of(new MoveAllCreaturesAction(), new RemoveDeadEntitiesAction(), new RespawnGrassAction(), new RespawnRabbitsAction());

    public Simulation(GameMap gameMap, EntityFactory entityFactory, EntityRenderer entityRenderer, GameMapConsoleRenderer gameMapConsoleRenderer) {
        this.gameMap = gameMap;
        this.entityFactory = entityFactory;
        this.entityRenderer = entityRenderer;
        this.gameMapConsoleRenderer = gameMapConsoleRenderer;

        this.initActions = List.of(new SpawnRabbitsAction(), new SpawnGrassAction(), new SpawnFoxesAction(), new SpawnRocksAction(), new SpawnTreesAction());
        executeInitActions();
    }

    public void nextTurn() {
        executeTurnActions();
        gameMapConsoleRenderer.render(gameMap, entityRenderer);
        System.out.println();
        turnsAmount++;
        System.out.printf("amount of turns %d%n", turnsAmount);
    }

    public synchronized void startSimulation() {
        isRunning = true;
        while (isRunning) {
            nextTurn();
            sleep();
        }

    }

    public synchronized void pauseSimulation() {
        isEndlessLoop = false;
    }


    public synchronized void quitSimulation() {
        isQuit = true;
        this.notify();
    }

    public void runSimulation() {

        try {
            while (true) {
                synchronized (this) {
                    while (!isNextTurn && !isEndlessLoop && !isQuit) {
                        this.wait();
                    }

                }
                if (isQuit) {
                    return;
                }

                executeTurnActions();
                gameMapConsoleRenderer.render(gameMap, entityRenderer);
                System.out.println();
                turnsAmount++;
                System.out.printf("amount of turns %d%n", turnsAmount);
                Thread.sleep(1000);
                isNextTurn = false;

            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void executeInitActions() {
        for (Action a : initActions) {
            a.execute(gameMap, entityFactory);

        }
    }

    private void executeTurnActions() {
        for (Action b : turnActions) {
            b.execute(gameMap, entityFactory);
        }
    }

    private void sleep() {
        try {
            Thread.sleep(SimulationSettings.SLEEP_TIME);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
