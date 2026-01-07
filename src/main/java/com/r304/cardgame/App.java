package com.r304.cardgame;

import com.r304.cardgame.builder.Game;
import com.r304.cardgame.builder.HighCardNormalDeck;
import com.r304.cardgame.controller.GameController;
import com.r304.cardgame.view.CommandLineView;
import com.r304.cardgame.view.GameSwing;

public class App {

    public static void main(String[] args) {

        GameSwing gs = new GameSwing();
        gs.createAndShowGUI();

        Game game = new HighCardNormalDeck().getGame();

        GameController gc = new GameController(game, gs);

        gc.runOneStep();

        CommandLineView cli = new CommandLineView();
        gc.addView(cli);
        new Thread(() -> cli.startInputLoop()).start();

    }
}