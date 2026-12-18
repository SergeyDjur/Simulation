package main;

import main.action.*;
import main.action.Action;
import main.factory.EntityFactory;
import main.gamemap.GameMap;
import main.renderer.SpriteProvider;
import main.renderer.GameMapConsoleRenderer;
import main.utils.SimulationSettings;

import java.util.List;

public class Simulation {

    private final GameMap gameMap;
    private final EntityFactory entityFactory;
    private final SpriteProvider spriteProvider;
    private final GameMapConsoleRenderer gameMapConsoleRenderer;
    private int turnsAmount = 0;
    private final List<Action> initActions;
    private final List<Action> turnActions = List.of(new MoveAllCreaturesAction(), new RemoveDeadEntitiesAction(), new RespawnGrassAction(), new RespawnRabbitsAction());

    public Simulation(GameMap gameMap, EntityFactory entityFactory, SpriteProvider spriteProvider, GameMapConsoleRenderer gameMapConsoleRenderer) {
        this.gameMap = gameMap;
        this.entityFactory = entityFactory;
        this.spriteProvider = spriteProvider;
        this.gameMapConsoleRenderer = gameMapConsoleRenderer;

        this.initActions = List.of(new SpawnRabbitsAction(), new SpawnGrassAction(), new SpawnFoxesAction(), new SpawnRocksAction(), new SpawnTreesAction());
        executeActions(initActions);
    }

    public void nextTurn() {
        executeActions(turnActions);
        gameMapConsoleRenderer.render(gameMap, spriteProvider);
        System.out.println();
        turnsAmount++;
        System.out.println(turnsAmount);
        sleep();
    }

    public void startSimulation() {
        while (true) {
            nextTurn();
        }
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
            Thread.currentThread().interrupt();
        }
    }

}

