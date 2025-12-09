package com.codecraft.guessinggame.model;

public class Game {
    private int targetNumber;
    private int attempts;

    public Game(int targetNumber) {
        this.targetNumber = targetNumber;
        this.attempts = 0;
    }

    public int getTargetNumber() {
        return targetNumber;
    }

    public int getAttempts() {
        return attempts;
    }

    public void incrementAttempts() {
        this.attempts++;
    }
}