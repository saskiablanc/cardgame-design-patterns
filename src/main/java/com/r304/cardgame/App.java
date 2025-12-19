package com.r304.cardgame;

import com.r304.cardgame.controller.GameController;
import com.r304.cardgame.model.Deck;
import com.r304.cardgame.strategy.HighCardGameEvaluator;
import com.r304.cardgame.view.CommandLineView;
import com.r304.cardgame.view.GameSwing;
import com.r304.cardgame.view.GameViewables;

public class App {
    public static void main(String[] args) {
        Deck deck = new Deck();
        HighCardGameEvaluator evaluator = new HighCardGameEvaluator();

        // Pattern Composite : créer un conteneur de vues
        GameViewables views = new GameViewables();

        // Créer le contrôleur avec le composite
        GameController controller = new GameController(views, deck, evaluator);

        // Pattern Observateur : ajouter la première vue (console)
        CommandLineView cli = new CommandLineView();
        views.addView(cli);

        // Pattern Observateur : ajouter la deuxième vue (Swing)
        GameSwing swing = new GameSwing();
        views.addView(swing);

        // Démarrer la boucle d'entrée console dans un thread séparé
        // La console appellera runOneStep() dans startInputLoop()
        new Thread(() -> cli.startInputLoop()).start();

        // Afficher l'interface Swing dans l'EDT (Event Dispatch Thread)
        // GameSwing appellera runOneStep() dans createAndShowGUI()
        javax.swing.SwingUtilities.invokeLater(() -> swing.createAndShowGUI());
    }
}