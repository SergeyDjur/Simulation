package main;

public class SimulationController {
    private final Simulation simulation;

    public SimulationController(Simulation simulation) {
        this.simulation = simulation;
    }

    public void startSimulation() {
        simulation.startSimulation();
    }

    public void pauseSimulation() {
        simulation.pauseSimulation();
    }

    public void resumeSimulation() {
        simulation.resumeSimulation();
    }

    public void nextTurn() {
        simulation.nextTurn();
    }

    public void quitSimulation() {
        simulation.quitSimulation();
    }
}
