package main;

public class GameController {
    private final Simulation simulation;

    public GameController(Simulation simulation) {

        this.simulation = simulation;
    }


    public void makeNextTurn() {
        simulation.makeNextTurn();
    }

    public void startEndlessSimulation() {
        simulation.startEndlessSimulation();
    }

    public void pauseSimulation() {
        simulation.setOnPause();
    }
    public void quitSimulation () {
        simulation.quitGame();
    }
}
