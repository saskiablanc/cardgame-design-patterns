package com.r304.cardgame.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Deck {
    private ArrayList<PlayingCard> cards;

    public Deck() {
        cards = new ArrayList<>();
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                cards.add(new PlayingCard(rank, suit));
            }
        }
    }

    public void shuffle() {
        Random rand = new Random();
        // 52 échanges aléatoires
        for (int i = 0; i < 52; i++) {
            int index1 = rand.nextInt(cards.size());
            int index2 = rand.nextInt(cards.size());
            Collections.swap(cards, index1, index2);
        }
    }

    public PlayingCard deal() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.remove(0);
    }

    public void addCard(PlayingCard card) {
        cards.add(card);
    }

    public int size() {
        return cards.size();
    }
}