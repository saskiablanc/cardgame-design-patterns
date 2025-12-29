package com.r304.cardgame;

import com.r304.cardgame.builder.Game;
import com.r304.cardgame.builder.SmallHighCardGameBuilder;
import com.r304.cardgame.controller.GameController;
import com.r304.cardgame.view.CommandLineView;
import com.r304.cardgame.view.GameSwing;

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
        
        // Pour démontrer l'adapter :
        /*
        GameViewable swing2 = new GameSwing();
        JeuVisible vueAdaptee = new GameSwingAdapter(swing2);
        vueAdaptee.setController(gc);
        vueAdaptee.demandeNomJoueur();  // Appelle target.promptForPlayerName()
        */
    }
}