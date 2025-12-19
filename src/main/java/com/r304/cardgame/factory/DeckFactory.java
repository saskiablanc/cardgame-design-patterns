package com.r304.cardgame.factory;

import com.r304.cardgame.model.Deck;

public class DeckFactory {
    public static Deck makeDeck(DeckType type) {
        switch (type) {
            case Normal:
                return new Deck(); // Deck standard 52 cartes
            case Small:
                return new Deck(); // Pour l'instant même chose
            default:
                return new Deck();
        }
    }
}