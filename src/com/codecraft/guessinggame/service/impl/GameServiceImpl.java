package com.codecraft.guessinggame.service.impl;

import com.codecraft.guessinggame.service.GameService;
import com.codecraft.guessinggame.model.Game;

public class GameServiceImpl implements GameService {

    @Override
    public String checkGuess(Game game, int userGuess) {
        game.incrementAttempts();

        if (userGuess == game.getTargetNumber()) {
            return "CORRECT";
        } else if (userGuess > game.getTargetNumber()) {
            return "Too High! Try again.";
        } else {
            return "Too Low! Try again.";
        }
    }
}