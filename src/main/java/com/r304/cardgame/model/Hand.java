package com.r304.cardgame.model;

import java.util.ArrayList;

public class Hand {
    private ArrayList<PlayingCard> cards;

    public Hand() {
        cards = new ArrayList<>();
    }

    public void addCard(PlayingCard card) {
        cards.add(card);
    }

    public PlayingCard removeCard(int index) {
        if (index >= 0 && index < cards.size()) {
            return cards.remove(index);
        }
        return null;
    }

    public ArrayList<PlayingCard> getCards() {
        return cards;
    }

    public void clear() {
        cards.clear();
    }

    public int size() {
        return cards.size();
    }
}