package main;

import main.action.*;
import main.action.Action;
import main.factory.EntityFactory;
import main.factory.GameMapFactory;
import main.gameMap.GameMap;
import main.renderer.EntityRenderer;
import main.renderer.GameMapConsoleRenderer;
import main.utils.GameMapUtils;

import java.util.List;


public class Simulation {
    private final GameMapFactory gameMapFactory;

    private final GameMap gameMap;
    private final EntityFactory entityFactory;
    private final EntityRenderer entityRenderer;
    private final GameMapConsoleRenderer gameMapConsoleRenderer;
    private volatile boolean isNextTurn = false;
    private volatile boolean isPaused = false;
    private volatile boolean isEndlessLoop = false;
    private volatile boolean isQuit = false;


    public Simulation(GameMapFactory gameMapFactory, GameMap gameMap, EntityFactory entityFactory, EntityRenderer entityRenderer, GameMapConsoleRenderer gameMapConsoleRenderer) {
        this.gameMapFactory = gameMapFactory;

        this.gameMap = gameMap;
        this.entityFactory = entityFactory;
        this.entityRenderer = entityRenderer;
        this.gameMapConsoleRenderer = gameMapConsoleRenderer;

    }

    List<Action> initActions = List.of(new PlaceRabbitsAction(), new PlaceGrassAction(), new PlaceFoxesAction(), new PlaceRocksAction(), new PlaceTreesAction());
    List<Action> turnActions = List.of(new MoveAllCreaturesAction());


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

    public synchronized void makeNextTurn() {
        isNextTurn = true;
        this.notify();
    }

    public synchronized void startEndlessSimulation() {
        isEndlessLoop = true;
        this.notify();
    }

    public synchronized void setOnPause() {
        isEndlessLoop = false;
        isPaused = true;

    }


    public synchronized void quitGame() {
        isNextTurn = false;
        isEndlessLoop = false;
        isQuit = true;
        this.notify();
    }


    public void startSimulation() {
        executeInitActions();
        int turnsAmount = 0;

        try {
            while (true) {
                if (isQuit == true) {
                    return;
                }
                synchronized (this) {
                    while (!isNextTurn && !isEndlessLoop) {
                        this.wait();
                    }
                }


                if (GameMapUtils.isLessMinAmountGrass(gameMap)) {
                    Action addGrass = new PlaceGrassAction();
                    addGrass.execute(gameMap, entityFactory);
                }
                if (GameMapUtils.isLessMinAmountRabbits(gameMap)) {
                    Action addRabbits = new PlaceRabbitsAction();
                    addRabbits.execute(gameMap, entityFactory);
                }
                executeTurnActions();
                gameMapConsoleRenderer.render(gameMap, entityRenderer);
                System.out.println();
                turnsAmount++;
                System.out.println("amount of turns " + " " + turnsAmount);
                Thread.sleep(2000);
                isNextTurn = false;
                
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}
