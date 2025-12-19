package com.r304.cardgame.builder;

import com.r304.cardgame.factory.DeckFactory;
import com.r304.cardgame.factory.DeckType;
import com.r304.cardgame.factory.EvaluatorFactory;
import com.r304.cardgame.factory.EvaluatorType;

public class SmallHighCardGameBuilder implements GameBuilder {

    @Override
    public Game getGame() {
        return new Game(
                DeckFactory.makeDeck(DeckType.Small),
                EvaluatorFactory.makeEvaluator(EvaluatorType.High));
    }
}