package com.r304.cardgame.strategy;
import java.util.List;

import com.r304.cardgame.model.Player;

public interface GameEvaluator {
    public Player evaluateWinner(List<Player> players);
    }

