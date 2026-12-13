package main;

import main.utils.UserCommands;

public class UserMenu {
    public UserMenu() {

    }

    public void print() {
        System.out.printf("to put on pause press %s%n", UserCommands.PAUSE_COMMAND);
        System.out.printf("to make next turn press %s%n", UserCommands.NEXT_TURN_COMMAND);
        System.out.printf("to start  simulation press %s%n", UserCommands.RUN_COMMAND);
        System.out.printf("to quit simulation press %s%n", UserCommands.QUIT_COMMAND);
    }
}
