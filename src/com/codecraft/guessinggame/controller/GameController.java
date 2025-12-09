package com.codecraft.guessinggame.controller;

import com.codecraft.guessinggame.dao.GameDao;
import com.codecraft.guessinggame.model.Game;
import com.codecraft.guessinggame.service.GameService;
import com.codecraft.guessinggame.view.GUI;

public class GameController {

    private GameDao gameDao;
    private GameService gameService;

    public GameController(GameDao gameDao, GameService gameService) {
        this.gameDao = gameDao;
        this.gameService = gameService;
    }

    public void start() {
        // 1. Initialize Game
        Game game = gameDao.createNewGame();
        boolean hasWon = false;
        
        GUI.display("Welcome to the Guessing Game!\nGuess a number between 1 and 100.");

        // 2. Game Loop
        while (!hasWon) {
            // Get input from View
            int userGuess = GUI.acceptNumber("Enter your guess:");
            
            // Check if user clicked Cancel
            if (userGuess == -1) {
                GUI.display("Game Cancelled.");
                return;
            }

            // Process logic via Service
            String result = gameService.checkGuess(game, userGuess);

            // Handle Result
            if (result.equals("CORRECT")) {
                hasWon = true;
                String successMessage = "Congratulations!\n" +
                        "The Number was: " + game.getTargetNumber() + "\n" +
                        "Your Guess: " + userGuess + "\n" +
                        "Total Attempts: " + game.getAttempts();
                GUI.display(successMessage);
            } else {
                // Show Too High / Too Low
                GUI.display(result);
            }
        }
    }
}