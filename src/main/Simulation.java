package main;

import main.action.*;
import main.action.Action;
import main.entity.*;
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


    public Simulation(GameMap gameMap, Renderer renderer) {
        this.gameMap = gameMap;
        this.entityFactory = new EntityFactory();
        this.renderer = renderer;


        this.initActions = List.of(
                new SpawnAction(c -> entityFactory.create(Rabbit.class, c), SimulationSettings.MAX_RABBITS_DENSITY),
                new SpawnAction(c -> entityFactory.create(Fox.class, c), SimulationSettings.MAX_FOXES_DENSITY),
                new SpawnAction(c -> entityFactory.create(Grass.class, c), SimulationSettings.MAX_GRASS_DENSITY),
                new SpawnAction(c -> entityFactory.create(Rock.class, c), SimulationSettings.MAX_ROCKS_DENSITY),
                new SpawnAction(c -> entityFactory.create(Tree.class, c), SimulationSettings.MAX_TREES_DENSITY)

        );
        this.turnActions = List.of(
                new MoveAllCreaturesAction(),
                new RemoveDeadEntitiesAction(),

                new RespawnAction(c -> entityFactory.create(Rabbit.class, c), Rabbit.class, SimulationSettings.MAX_RABBITS_DENSITY,SimulationSettings.MIN_AMOUNT_RABBITS),
                new RespawnAction(c -> entityFactory.create(Grass.class, c), Grass.class, SimulationSettings.MAX_GRASS_DENSITY,SimulationSettings.MIN_AMOUNT_GRASS)


        );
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
            action.execute(gameMap);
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

