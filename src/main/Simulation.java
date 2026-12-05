package main;

import main.action.*;
import main.action.Action;
import main.entity.Grass;
import main.entity.Rabbit;
import main.factory.EntityFactory;
import main.gameMap.GameMap;
import main.renderer.EntityRenderer;
import main.renderer.GameMapConsoleRenderer;
import main.utils.GameMapUtils;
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


    public Simulation( GameMap gameMap, EntityFactory entityFactory, EntityRenderer entityRenderer, GameMapConsoleRenderer gameMapConsoleRenderer) {
        this.gameMap = gameMap;
        this.entityFactory = entityFactory;
        this.entityRenderer = entityRenderer;
        this.gameMapConsoleRenderer = gameMapConsoleRenderer;

    }

    List<Action> initActions = List.of(new SpawnRabbitsAction(), new SpawnGrassAction(), new SpawnFoxesAction(), new SpawnRocksAction(), new SpawnTreesAction());
    List<Action> turnActions = List.of(new MoveAllCreaturesAction(),new RemoveDeadEntitiesAction());


    public void executeInitActions() {
        for (Action a : initActions) {
            a.execute(gameMap, entityFactory);

        }
    }

    public void executeTurnActions() {
        for (Action b : turnActions) {
            b.execute(gameMap, entityFactory);
        }
    }

    public synchronized void nextTurn() {
        isNextTurn = true;
        this.notify();
    }

    public synchronized void startSimulation() {
        isEndlessLoop = true;
        this.notify();
    }

    public synchronized void pauseSimulation() {
        isEndlessLoop = false;
    }


    public synchronized void quitSimulation() {
        isQuit = true;
        this.notify();
    }


    public void runSimulation() {
        executeInitActions();
        int turnsAmount = 0;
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
                if (GameMapUtils.isLessMinAmountEntity(gameMap, Grass.class, SimulationSettings.MIN_AMOUNT_GRASS)) {
                    Action addGrass = new SpawnGrassAction();
                    addGrass.execute(gameMap, entityFactory);
                }
                if (GameMapUtils.isLessMinAmountEntity(gameMap, Rabbit.class,SimulationSettings.MIN_AMOUNT_RABBITS)) {
                    Action addRabbits = new SpawnRabbitsAction();
                    addRabbits.execute(gameMap, entityFactory);
                }

                executeTurnActions();
                gameMapConsoleRenderer.render(gameMap, entityRenderer);
                System.out.println();
                turnsAmount++;
                System.out.printf("amount of turns %d%n", turnsAmount);
                Thread.sleep(2000);
                isNextTurn = false;


            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}
