package main.threads;

import main.Simulation;

public class SimulationRunner extends Thread {
    private final Simulation simulation;

    public SimulationRunner(Simulation simulation) {
        this.simulation = simulation;
    }

    @Override
    public void run() {
        simulation.startSimulation();
    }
}
