package main;

public class GameController {
    private final SimulationControls simulationControls;

    public GameController(SimulationControls simulationControls) {
        this.simulationControls = simulationControls;

    }

    public void nextTurn() {
        simulationControls.nextTurn();
    }

    public void startSimulation() {
        simulationControls.startSimulation();
    }

    public void pauseSimulation() {
        simulationControls.pauseSimulation();
    }

    public void quitSimulation() {
        simulationControls.quitSimulation();
    }
}
