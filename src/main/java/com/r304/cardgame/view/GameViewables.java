package com.r304.cardgame.view;

import java.util.ArrayList;
import java.util.List;
import com.r304.cardgame.controller.GameController;

/**
 * Pattern Composite : permet de traiter une collection de vues
 * exactement comme une seule vue.
 * 
 * Le contrôleur ne voit qu'une seule interface GameViewable,
 * mais en réalité les appels sont transmis à toutes les vues enregistrées.
 */
public class GameViewables implements GameViewable {
    private final List<GameViewable> views;
    private GameController controller;

    public GameViewables() {
        this.views = new ArrayList<>();
    }

    /**
     * Ajoute une nouvelle vue à la liste des vues observatrices.
     * Pattern Observateur : permet d'ajouter dynamiquement des vues.
     */
    public void addView(GameViewable view) {
        if (view != null && !views.contains(view)) {
            views.add(view);
            // Informer la nouvelle vue du contrôleur existant
            if (controller != null) {
                view.setController(controller);
            }
        }
    }

    /**
     * Retire une vue de la liste.
     */
    public void removeView(GameViewable view) {
        views.remove(view);
    }

    /**
     * Retourne le nombre de vues enregistrées.
     */
    public int getViewCount() {
        return views.size();
    }

    // ========== Implémentation de GameViewable ==========
    // Chaque méthode transmet l'appel à TOUTES les vues

    @Override
    public void setController(GameController controller) {
        this.controller = controller;
        // Propager à toutes les vues existantes
        for (GameViewable view : views) {
            view.setController(controller);
        }
    }

    @Override
    public void promptForPlayerName() {
        for (GameViewable view : views) {
            view.promptForPlayerName();
        }
    }

    @Override
    public void showPlayerName(int playerIndex, String name) {
        for (GameViewable view : views) {
            view.showPlayerName(playerIndex, name);
        }
    }

    @Override
    public void showFaceDownCardForPlayer(int playerIndex, String name) {
        for (GameViewable view : views) {
            view.showFaceDownCardForPlayer(playerIndex, name);
        }
    }

    @Override
    public void promptForFlip() {
        for (GameViewable view : views) {
            view.promptForFlip();
        }
    }

    @Override
    public void showCardForPlayer(int playerIndex, String name, String rank, String suit) {
        for (GameViewable view : views) {
            view.showCardForPlayer(playerIndex, name, rank, suit);
        }
    }

    @Override
    public void showWinner(String winnerText) {
        for (GameViewable view : views) {
            view.showWinner(winnerText);
        }
    }

    @Override
    public void promptForNewGame() {
        for (GameViewable view : views) {
            view.promptForNewGame();
        }
    }

    @Override
    public void showTieBreak() {
        for (GameViewable view : views) {
            view.showTieBreak();
        }
    }
}