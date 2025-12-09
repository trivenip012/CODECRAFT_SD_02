package com.codecraft.guessinggame.service;

import com.codecraft.guessinggame.model.Game;

public interface GameService {
    String checkGuess(Game game, int userGuess);
}