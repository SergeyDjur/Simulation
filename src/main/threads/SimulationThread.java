package main;

import main.simulation.SimulationRunner;

public class SimulationThread extends Thread {

    private final SimulationRunner simulationRunner;

    public SimulationThread(SimulationRunner simulationRunner) {

        this.simulationRunner = simulationRunner;
    }

    @Override
    public void run() {
        simulationRunner.runSimulation();
    }
}
