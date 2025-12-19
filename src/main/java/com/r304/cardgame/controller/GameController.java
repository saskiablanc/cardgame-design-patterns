package com.r304.cardgame.controller;

import java.util.ArrayList;

import com.r304.cardgame.model.*;
import com.r304.cardgame.view.GameViewable;
import com.r304.cardgame.view.GameViewables;
import com.r304.cardgame.strategy.GameEvaluator;

public class GameController {

    private enum GameState {
        AddingPlayers, CardsDealt, WinnerRevealed
    }

    private Deck deck;
    private GameViewable view;
    private GameState state;
    private final ArrayList<Player> players;
    private final GameEvaluator evaluator;
    private static final int MAX_PLAYERS = 5;

    public GameController(GameViewable view, Deck deck, GameEvaluator evaluator) {
        this.view = view;
        this.deck = deck;
        this.evaluator = evaluator;
        this.players = new ArrayList<>();
        this.state = GameState.AddingPlayers;
        this.view.setController(this);
    }

    /**
     * Pattern Observateur : permet d'ajouter dynamiquement une nouvelle vue.
     * Cette méthode ne fonctionne que si la vue actuelle est un GameViewables
     * (composite).
     */
    public void addView(GameViewable newView) {
        if (view instanceof GameViewables) {
            GameViewables composite = (GameViewables) view;
            composite.addView(newView);
            newView.setController(this);
            // Mettre à jour la nouvelle vue avec l'état actuel
            runOneStep();
        }
    }

    /**
     * Remplace la boucle infinie run() par une exécution d'une seule étape.
     * Cette méthode met à jour toutes les vues en fonction de l'état actuel du jeu.
     */
    public void runOneStep() {
        switch (state) {
            case AddingPlayers:
                view.promptForPlayerName();
                break;
            case CardsDealt:
                view.promptForFlip();
                break;
            case WinnerRevealed:
                view.promptForNewGame();
                break;
        }
    }

    public void addPlayer(String name) {
        if (state != GameState.AddingPlayers)
            return;
        if (players.size() >= MAX_PLAYERS)
            return;
        players.add(new Player(name));
        view.showPlayerName(players.size() - 1, name);
        // Pas besoin de runOneStep() ici car l'état ne change pas
    }

    public void startGame() {
        if (state != GameState.AddingPlayers)
            return;
        if (players.isEmpty())
            return;

        deck.shuffle();
        // distribuer 1 carte à chaque joueur face cachée
        for (Player p : players) {
            PlayingCard card = deck.deal();
            if (card != null)
                p.addCard(card);
            view.showFaceDownCardForPlayer(players.indexOf(p), p.getName());
        }
        state = GameState.CardsDealt;
        runOneStep(); // Mettre à jour les vues avec le nouvel état
    }

    public void handleInput(String input) {
        if (input == null)
            input = "";
        input = input.trim();

        switch (state) {
            case AddingPlayers:
                if (input.equalsIgnoreCase("start")) {
                    startGame();
                } else if (!input.isEmpty()) {
                    addPlayer(input);
                    runOneStep();
                }
                break;

            case CardsDealt:
                // expecting flip command (e.g., "flip" or Enter)
                flipCards();
                break;

            case WinnerRevealed:
                // rebuild and redeal immediately
                rebuildDeck();
                break;
        }
    }

    public void flipCards() {
        if (state != GameState.CardsDealt)
            return;

        for (Player p : players) {
            if (p.getHand().getCards().isEmpty())
                continue;
            PlayingCard card = p.getHand().getCards().get(0);
            card.flip();
            view.showCardForPlayer(players.indexOf(p), p.getName(), card.getRank().name(), card.getSuit().name());
        }

        // déléguer l'évaluation à la stratégie
        Player winner = evaluator.evaluateWinner(players);

        if (winner != null) {
            PlayingCard winningCard = winner.getHand().getCards().get(0);
            StringBuilder sb = new StringBuilder();
            sb.append("Winner: ").append(winner.getName())
                    .append(" - ")
                    .append(winningCard.getRank().name())
                    .append(" of ")
                    .append(winningCard.getSuit().name());
            view.showWinner(sb.toString());
        } else {
            view.showWinner("No winner (no cards)");
        }

        state = GameState.WinnerRevealed;
        runOneStep();
    }

    public void rebuildDeck() {
        if (state != GameState.WinnerRevealed)
            return;

        // récupérer toutes les cartes et les remettre dans le deck
        for (Player p : players) {
            for (PlayingCard card : new ArrayList<>(p.getHand().getCards())) {
                if (card.isFaceUp())
                    card.flip();
                deck.addCard(card);
            }
            p.clearHand();
        }

        // reshuffle and redeal
        deck.shuffle();

        for (Player p : players) {
            PlayingCard card = deck.deal();
            if (card != null)
                p.addCard(card);
            view.showFaceDownCardForPlayer(players.indexOf(p), p.getName());
        }

        state = GameState.CardsDealt;
        runOneStep();
    }

}