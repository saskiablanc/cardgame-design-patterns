package com.r304.cardgame.adapter;

import com.r304.cardgame.controller.GameController;
import com.r304.cardgame.view.GameViewable;

/**
 * Pattern Adapter
 */
public class GameSwingAdapter implements JeuVisible {

    private final GameViewable target;

    public GameSwingAdapter(GameViewable target) {
        this.target = target;
    }

    @Override
    public void demandeNomJoueur() {
        target.promptForPlayerName();
    }

    @Override
    public void demandeRetournerCarte() {
        target.promptForFlip();
    }

    @Override
    public void demandeNouveauJeu() {
        target.promptForNewGame();
    }

    @Override
    public void montreNomJoueur(int index, String nom) {
        target.showPlayerName(index, nom);
    }

    @Override
    public void montreFaceCacheJoueur(int index, String nom) {
        target.showFaceDownCardForPlayer(index, nom);
    }

    @Override
    public void montreCarteJoueur(int index, String nom, String rang, String couleur) {
        target.showCardForPlayer(index, nom, rang, couleur);
    }

    @Override
    public void montreGagnant(String nom) {
        target.showWinner(nom);
    }

    @Override
    public void setController(GameController gc) {
        target.setController(gc);
    }
}