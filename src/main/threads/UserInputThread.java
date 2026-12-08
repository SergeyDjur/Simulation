package main.threads;

import main.UserInput;

public class UserInputThread extends Thread {
    private final UserInput userInput;

    public UserInputThread(UserInput userInput) {
        this.userInput = userInput;
    }

    @Override
    public void run() {
        userInput.readCommand();
    }
}
