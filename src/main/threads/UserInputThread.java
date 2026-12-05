package main.threads;

import main.UserInput;
import main.GameController;

public class UserInputThread extends Thread {
    private final UserInput userInput;

    public UserInputThread(GameController gameController) {
        this.userInput = new UserInput(gameController);

    }

    @Override
    public void run() {
        userInput.readCommand();
    }

}
