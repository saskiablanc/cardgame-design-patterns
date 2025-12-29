package com.r304.cardgame.view;

import com.r304.cardgame.controller.GameController;


public interface JeuVisible {
    
    void setController(GameController gc);
    
    void demandeNomJoueur();
    
    void demandeRetournerCarte();
    
    void demandeNouveauJeu();

    void montreNomJoueur(int index, String nom);

    void montreFaceCacheJoueur(int index, String nom);

    void montreCarteJoueur(int index, String nom, String rang, String couleur);
    
    void montreGagnant(String nom);
}