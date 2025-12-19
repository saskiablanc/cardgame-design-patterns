package com.r304.cardgame.model;

public class PlayingCard {
    private final Rank rank;
    private final Suit suit;
    private boolean isFaceUp;

    public PlayingCard(Rank rank, Suit suit) {
        this.rank = rank;
        this.suit = suit;
        this.isFaceUp = false;
    }

    public void flip() {
        this.isFaceUp = !this.isFaceUp;
    }

    public boolean isFaceUp() {
        return isFaceUp;
    }

    public Rank getRank() {
        return rank;
    }

    public Suit getSuit() {
        return suit;
    }

    @Override
    public String toString() {
        if (isFaceUp) {
            return rank + " of " + suit;
        }
        return "[Face down]";
    }
}