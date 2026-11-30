package main;

public class SimulationThread extends Thread {

    private final Simulation simulation;

    public SimulationThread(Simulation simulation) {
        this.simulation = simulation;
    }

    @Override
    public void run() {
        simulation.startSimulation();
    }
}
