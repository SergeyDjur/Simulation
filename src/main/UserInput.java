package main;

import java.util.Scanner;

public class UserInput {
    private final Scanner scanner;
    private final GameController gameController;
    private boolean isWorking = true;
    private static final char PAUSE_COMMAND = 'P';
    private static final char NEXT_TURN_COMMAND = 'N';
    private static final char ENDLESS_SIMULATION_COMMAND = 'S';
    private static final char QUIT_SIMULATION_COMMAND = 'Q';

    public UserInput(GameController gameController) {
        this.scanner = new Scanner(System.in);
        this.gameController = gameController;
    }
    
    public void commandListener() {

        while (isWorking) {

            String command = scanner.nextLine();

            if (command.length() != 1) {
                System.out.println("type a value");
                continue;
            }
            char input = command.charAt(0);

            if (!Character.isLetter(input)) {
                System.out.println("only letters allowed");
                continue;

            }
            if (command.equalsIgnoreCase("P")) {
                gameController.pauseSimulation();
            }

            if (command.equalsIgnoreCase("N")) {

                gameController.makeNextTurn();

            }
            if (command.equalsIgnoreCase("S")) {
                gameController.startEndlessSimulation();
            }
            if (command.equalsIgnoreCase("Q")) {
                gameController.quitSimulation();
                isWorking = false;
                scanner.close();
            }
            if (!command.equalsIgnoreCase("p") && !command.equalsIgnoreCase("n") && !command.equalsIgnoreCase("s") && !command.equalsIgnoreCase("q")) {
                System.out.println("unknown command");
            }
        }
    }

}
