package main;

import main.action.*;
import main.action.Action;
import main.factory.EntityFactory;
import main.gamemap.GameMap;
import main.renderer.Renderer;
import main.utils.SimulationSettings;

import java.util.List;

public class Simulation {

    private final GameMap gameMap;
    private final EntityFactory entityFactory;
    private final Renderer renderer;
    private int turnsAmount = 0;
    private final List<Action> initActions;
    private final List<Action> turnActions;

    public Simulation(GameMap gameMap, EntityFactory entityFactory, Renderer render) {
        this.gameMap = gameMap;
        this.entityFactory = entityFactory;
        this.renderer = render;
        this.initActions = List.of(new SpawnRabbitsAction(), new SpawnGrassAction(), new SpawnFoxesAction(), new SpawnRocksAction(), new SpawnTreesAction());
        this.turnActions = List.of(new MoveAllCreaturesAction(), new RemoveDeadEntitiesAction(), new RespawnGrassAction(), new RespawnRabbitsAction());
        executeActions(initActions);
    }

    public void nextTurn() {
        executeActions(turnActions);
        renderer.render(gameMap);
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

