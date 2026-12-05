package main.simulation;

public class GameController {
    private final SimulationControls simulationControls;

    public GameController( SimulationControls simulationControls) {
        this.simulationControls = simulationControls;

        //this.simulation = simulation;
    }


    public void nextTurn() {
       // simulation.nextTurn();
        simulationControls.nextTurn();
    }

    public void startSimulation() {
        //simulation.startSimulation();
        simulationControls.startSimulation();
    }

    public void pauseSimulation() {
        //simulation.pauseSimulation();
        simulationControls.pauseSimulation();
    }
    public void quitSimulation () {
       // simulation.quitSimulation();
        simulationControls.quitSimulation();
    }
}
