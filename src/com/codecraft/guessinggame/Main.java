package com.codecraft.guessinggame;

import com.codecraft.guessinggame.controller.GameController;
import com.codecraft.guessinggame.dao.GameDao;
import com.codecraft.guessinggame.dao.impl.GameDaoImpl;
import com.codecraft.guessinggame.service.GameService;
import com.codecraft.guessinggame.service.impl.GameServiceImpl;

public class Main {

    public static void main(String[] args) {
        // 1. Create instances of DAO and Service
        GameDao gameDao = new GameDaoImpl();
        GameService gameService = new GameServiceImpl();

        // 2. Inject them into the Controller
        GameController controller = new GameController(gameDao, gameService);

        // 3. Start the application
        controller.start();
    }
}