package main;

public class SimulationController {
    private final Simulation simulation;
    private final Object monitor = new Object();
    private volatile boolean isRunning = true;
    private volatile boolean isPaused = true;

    public SimulationController(Simulation simulation) {
        this.simulation = simulation;
    }

    public void nextTurn() {
        synchronized (monitor) {
            isPaused = false;
            monitor.notifyAll();
            isPaused = true;
        }
    }

    public void setOnPause() {
        synchronized (monitor) {
            isPaused = true;
            monitor.notifyAll();
        }
    }

    public void resume() {
        synchronized (monitor) {
            isPaused = false;
            monitor.notifyAll();
        }
    }

    public void stop() {
        synchronized (monitor) {
            isRunning = false;
            monitor.notifyAll();
        }
    }

}
