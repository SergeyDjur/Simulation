package main;

import java.util.Scanner;

public class UserInput {
    private final Scanner scanner;
    private final SimulationController simulationController;
    private boolean isWorking = true;
    private static final String PAUSE_COMMAND = "P";
    private static final String NEXT_TURN_COMMAND = "N";
    private static final String ENDLESS_SIMULATION_COMMAND = "S";
    private static final String QUIT_SIMULATION_COMMAND = "Q";
    private static final String RESUME_SIMULATION_COMMAND = "R";

    public UserInput(SimulationController simulationController) {
        this.simulationController = simulationController;

        this.scanner = new Scanner(System.in);

    }

    public void readCommand() {
        printMenu();
        while (isWorking) {

            String command = scanner.nextLine();
            if (!isSingleLetter(command)) {
                System.out.println("type a value");
                continue;
            }

            char input = command.charAt(0);

            if (!isLetter(input)) {
                System.out.println("only letters allowed");
                continue;
            }

            if (command.equalsIgnoreCase(PAUSE_COMMAND)) {
                simulationController.pauseSimulation();
            }

            if (command.equalsIgnoreCase(NEXT_TURN_COMMAND)) {
                simulationController.nextTurn();
            }
            if (command.equalsIgnoreCase(ENDLESS_SIMULATION_COMMAND)) {
                simulationController.startSimulation();
            }
            if (command.equalsIgnoreCase(QUIT_SIMULATION_COMMAND)) {
                isWorking = false;
                simulationController.quitSimulation();
                scanner.close();
            }
            if (command.equalsIgnoreCase(RESUME_SIMULATION_COMMAND)) {
                simulationController.resumeSimulation();
            }

            if (isWrongCommand(command)) {
                System.out.println("unknown command");
            }
        }
    }

    private boolean isLetter(char input) {
        return Character.isLetter(input);
    }

    private boolean isSingleLetter(String command) {
        return command.length() == 1;
    }

    private boolean isWrongCommand(String command) {
        return !command.equalsIgnoreCase(PAUSE_COMMAND) && !command.equalsIgnoreCase(NEXT_TURN_COMMAND) && !command.equalsIgnoreCase(ENDLESS_SIMULATION_COMMAND) && !command.equalsIgnoreCase(QUIT_SIMULATION_COMMAND) && !command.equalsIgnoreCase(RESUME_SIMULATION_COMMAND);
    }


    private void printMenu() {
        System.out.printf("to put on pause press %s%n", PAUSE_COMMAND);
        System.out.printf("to make next turn press %s%n", NEXT_TURN_COMMAND);
        System.out.printf("to start endless simulation press %s%n", ENDLESS_SIMULATION_COMMAND);
        System.out.printf("to quit simulation press %s%n", QUIT_SIMULATION_COMMAND);
        System.out.printf("to resume simulation press %s%n", RESUME_SIMULATION_COMMAND);
    }

}
