package com.r304.cardgame.model;

public class Player {
    private String name;
    private Hand hand;

    public Player(String name) {
        this.name = name;
        this.hand = new Hand();
    }

    public String getName() {
        return name;
    }

    public Hand getHand() {
        return hand;
    }

    public void addCard(PlayingCard card) {
        hand.addCard(card);
    }

    public PlayingCard removeCard(int index) {
        return hand.removeCard(index);
    }

    public void clearHand() {
        hand.clear();
    }

    @Override
    public String toString() {
        return "Player: " + name + " (" + hand.size() + " cards.)";
    }
}