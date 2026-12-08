package main;

import main.action.*;
import main.action.Action;
import main.factory.EntityFactory;
import main.gameMap.GameMap;
import main.renderer.EntityRenderer;
import main.renderer.GameMapConsoleRenderer;
import main.utils.SimulationSettings;
import org.w3c.dom.ls.LSOutput;

import java.util.List;

public class Simulation {

    private final GameMap gameMap;
    private final EntityFactory entityFactory;
    private final EntityRenderer entityRenderer;
    private final GameMapConsoleRenderer gameMapConsoleRenderer;
    private int turnsAmount = 0;
    private volatile boolean isRunning = false;
    private volatile boolean isPaused = false;
    private final List<Action> initActions;
    private final List<Action> turnActions = List.of(new MoveAllCreaturesAction(), new RemoveDeadEntitiesAction(), new RespawnGrassAction(), new RespawnRabbitsAction());

    public Simulation(GameMap gameMap, EntityFactory entityFactory, EntityRenderer entityRenderer, GameMapConsoleRenderer gameMapConsoleRenderer) {
        this.gameMap = gameMap;
        this.entityFactory = entityFactory;
        this.entityRenderer = entityRenderer;
        this.gameMapConsoleRenderer = gameMapConsoleRenderer;

        this.initActions = List.of(new SpawnRabbitsAction(), new SpawnGrassAction(), new SpawnFoxesAction(), new SpawnRocksAction(), new SpawnTreesAction());
        executeActions(initActions);
    }

    public void nextTurn() {
        executeActions(turnActions);
        gameMapConsoleRenderer.render(gameMap, entityRenderer);
        System.out.println();
        turnsAmount++;
        System.out.printf("amount of turns %d%n", turnsAmount);
    }

    public void startSimulation() {
        isRunning = true;
        while (isRunning) {
            if (isPaused) {
                continue;
            }
            nextTurn();
            sleep();
        }

    }

    public void pauseSimulation() {
        isPaused = true;

    }

    public void resumeSimulation() {
        isPaused = false;
    }

    public void quitSimulation() {
        isRunning = false;
    }

    private void executeActions(List<Action> actions) {
        for (Action action : actions) {
            action.execute(gameMap, entityFactory);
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

