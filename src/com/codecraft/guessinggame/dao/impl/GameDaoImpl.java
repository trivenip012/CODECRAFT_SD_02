package com.codecraft.guessinggame.dao.impl;

import com.codecraft.guessinggame.config.AppConfig;
import com.codecraft.guessinggame.dao.GameDao;
import com.codecraft.guessinggame.model.Game;
import java.util.Random;

public class GameDaoImpl implements GameDao {

    @Override
    public Game createNewGame() {
        Random random = new Random();
        // Generate number between MIN and MAX (Inclusive)
        int randomNumber = random.nextInt(AppConfig.MAX_NUMBER) + AppConfig.MIN_NUMBER;
        return new Game(randomNumber);
    }
}