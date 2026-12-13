package main;

import main.utils.UserCommands;

import java.util.Scanner;

public class UserInput {
    private final UserMenu userMenu;
    private final Scanner scanner;
    private final SimulationController simulationController;
    private boolean isWorking = true;


    public UserInput(SimulationController simulationController,UserMenu userMenu) {
        this.userMenu = userMenu;
        this.simulationController = simulationController;
        this.scanner = new Scanner(System.in);
    }

    public void readCommand() {
        userMenu.print();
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
                simulationController.stop();
                scanner.close();
            }
            if (command.equalsIgnoreCase(UserCommands.NEXT_TURN_COMMAND)) {
                simulationController.nextTurn();
            }

            if (command.equalsIgnoreCase(UserCommands.PAUSE_COMMAND)) {
                simulationController.setOnPause();
            }


            if (command.equalsIgnoreCase(UserCommands.RUN_COMMAND)) {
                simulationController.resume();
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
        return !command.equalsIgnoreCase(UserCommands.PAUSE_COMMAND) && !command.equalsIgnoreCase(UserCommands.NEXT_TURN_COMMAND) && !command.equalsIgnoreCase(UserCommands.RUN_COMMAND) && !command.equalsIgnoreCase(UserCommands.QUIT_COMMAND);
    }

}
