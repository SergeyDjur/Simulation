package main;

import main.utils.UserCommands;

import java.util.Scanner;

public class UserMenu {
    private final Scanner scanner;
    private final SimulationRunner simulationRunner;
    private boolean isWorking = true;

    public UserMenu(SimulationRunner simulationRunner) {
        this.scanner = new Scanner(System.in);

        this.simulationRunner = simulationRunner;
    }


    public void readCommand() {
        print();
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
            if (command.equalsIgnoreCase(UserCommands.QUIT_COMMAND)) {
                isWorking = false;
                simulationRunner.stop();
                scanner.close();
            } else if (command.equalsIgnoreCase(UserCommands.NEXT_TURN_COMMAND)) {
                simulationRunner.nextTurn();
            } else if (command.equalsIgnoreCase(UserCommands.PAUSE_COMMAND)) {
                simulationRunner.setOnPause();
            } else if (command.equalsIgnoreCase(UserCommands.RUN_COMMAND)) {
                simulationRunner.resume();
            } else {
                System.out.println("unknown command");
            }


        }
    }

    private void print() {
        System.out.printf("to put on pause press %s%n", UserCommands.PAUSE_COMMAND);
        System.out.printf("to make next turn press %s%n", UserCommands.NEXT_TURN_COMMAND);
        System.out.printf("to start  simulation press %s%n", UserCommands.RUN_COMMAND);
        System.out.printf("to quit simulation press %s%n", UserCommands.QUIT_COMMAND);
    }

    private boolean isLetter(char input) {
        return Character.isLetter(input);
    }

    private boolean isSingleLetter(String command) {
        return command.length() == 1;
    }

}
