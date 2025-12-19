package com.r304.cardgame.strategy;

import java.util.List;
import com.r304.cardgame.model.Player;
import com.r304.cardgame.model.PlayingCard;

public class LowCardGameEvaluator implements GameEvaluator {

    @Override
    public Player evaluateWinner(List<Player> players) {
        if (players == null || players.isEmpty())
            return null;

        Player best = null;
        PlayingCard bestCard = null;

        for (Player p : players) {
            if (p.getHand().getCards().isEmpty())
                continue;
            PlayingCard c = p.getHand().getCards().get(0);

            if (best == null) {
                best = p;
                bestCard = c;
                continue;
            }

            if (c.getRank().getValue() < bestCard.getRank().getValue()) {
                best = p;
                bestCard = c;
            } else if (c.getRank().getValue() == bestCard.getRank().getValue()) {
                if (c.getSuit().getValue() > bestCard.getSuit().getValue()) {
                    // on garde la même logique de break tie par couleur la plus haute
                    best = p;
                    bestCard = c;
                }
            }
        }

        return best;
    }
}