package main;

public class GameController {
    private final Simulation simulation;

    public GameController(Simulation simulation) {

        this.simulation = simulation;
    }


    public void nextTurn() {
        simulation.nextTurn();
    }

    public void startSimulation() {
        simulation.startSimulation();
    }

    public void pauseSimulation() {
        simulation.pauseSimulation();
    }
    public void quitSimulation () {
        simulation.quitSimulation();
    }
}
