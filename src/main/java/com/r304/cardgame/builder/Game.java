package com.r304.cardgame.builder;

import com.r304.cardgame.model.Deck;
import com.r304.cardgame.strategy.GameEvaluator;

public class Game {
    private final Deck deck;
    private final GameEvaluator gameEvaluator;

    public Game(Deck deck, GameEvaluator gameEvaluator) {
        this.deck = deck;
        this.gameEvaluator = gameEvaluator;
    }

    public Deck getDeck() {
        return deck;
    }

    public GameEvaluator getGe() {
        return gameEvaluator;
    }
}