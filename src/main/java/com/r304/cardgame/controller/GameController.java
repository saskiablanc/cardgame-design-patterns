package com.r304.cardgame.controller;

import java.util.ArrayList;

import com.r304.cardgame.builder.Game;
import com.r304.cardgame.model.Deck;
import com.r304.cardgame.model.Player;
import com.r304.cardgame.model.PlayingCard;
import com.r304.cardgame.strategy.GameEvaluator;
import com.r304.cardgame.view.GameViewable;
import com.r304.cardgame.view.GameViewables;

public class GameController {

    private enum GameState {
        AddingPlayers, CardsDealt, WinnerRevealed
    }

    private Deck deck;
    private GameViewables gameViewables;
    private GameState state;
    private final ArrayList<Player> players;
    private final GameEvaluator evaluator;
    private static final int MAX_PLAYERS = 5;

    public GameController(Game game, GameViewable _gameViewable) {
        this.deck = game.getDeck();
        this.gameViewables = new GameViewables();
        this.state = GameState.AddingPlayers;
        this.players = new ArrayList<>();
        this.evaluator = game.getGe();
        this.addView(_gameViewable);
    }

    public void addView(GameViewable newView) {
        gameViewables.addGameViewable(newView);
        newView.setController(this);
        runOneStep();
    }

    public void runOneStep() {
        switch (state) {
            case AddingPlayers:
                gameViewables.promptForPlayerName();
                break;
            case CardsDealt:
                gameViewables.promptForFlip();
                break;
            case WinnerRevealed:
                gameViewables.promptForNewGame();
                break;
        }
    }

    public void addPlayer(String name) {
        if (state != GameState.AddingPlayers)
            return;
        if (players.size() >= MAX_PLAYERS)
            return;
        players.add(new Player(name));
        gameViewables.showPlayerName(players.size() - 1, name); // ← CORRECTION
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
            gameViewables.showFaceDownCardForPlayer(players.indexOf(p), p.getName()); // ← CORRECTION
        }
        state = GameState.CardsDealt;
        runOneStep();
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
                flipCards();
                break;

            case WinnerRevealed:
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
            gameViewables.showCardForPlayer(players.indexOf(p), p.getName(),
                    card.getRank().name(), card.getSuit().name()); // ← CORRECTION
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
            gameViewables.showWinner(sb.toString()); // ← CORRECTION
        } else {
            gameViewables.showWinner("No winner (no cards)"); // ← CORRECTION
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
            gameViewables.showFaceDownCardForPlayer(players.indexOf(p), p.getName()); // ← CORRECTION
        }

        state = GameState.CardsDealt;
        runOneStep();
    }
}