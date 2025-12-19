package com.r304.cardgame;

import com.r304.cardgame.builder.Game;
import com.r304.cardgame.builder.SmallHighCardGameBuilder;
import com.r304.cardgame.controller.GameController;
import com.r304.cardgame.view.CommandLineView;
import com.r304.cardgame.view.GameSwing;

/**
 * Point d'entrée de l'application.
 * Utilise les patterns Factory et Builder pour créer une configuration de jeu.
 */
public class App {
    public static void main(String[] args) {
        GameSwing gs = new GameSwing();
        gs.createAndShowGUI();

        Game game = new SmallHighCardGameBuilder().getGame();

        GameController gc = new GameController(game, gs);

        gc.runOneStep();

        CommandLineView cli = new CommandLineView();
        gc.addView(cli);
        new Thread(() -> cli.startInputLoop()).start();
    }
}