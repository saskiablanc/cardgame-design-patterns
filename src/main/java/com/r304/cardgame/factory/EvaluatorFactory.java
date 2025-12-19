package com.r304.cardgame.factory;

import com.r304.cardgame.strategy.GameEvaluator;
import com.r304.cardgame.strategy.HighCardGameEvaluator;
import com.r304.cardgame.strategy.LowCardGameEvaluator;

public class EvaluatorFactory {
    public static GameEvaluator makeEvaluator(EvaluatorType type) {
        switch (type) {
            case High:
                return new HighCardGameEvaluator();
            case Low:
                return new LowCardGameEvaluator();
            default:
                return new HighCardGameEvaluator();
        }
    }
}