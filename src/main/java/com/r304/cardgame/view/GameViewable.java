package com.r304.cardgame.view;

import com.r304.cardgame.controller.GameController;

public interface GameViewable {
    void setController(GameController controller);

    void promptForPlayerName();

    void showPlayerName(int playerIndex, String name);

    void showFaceDownCardForPlayer(int playerIndex, String name);

    void promptForFlip();

    void showCardForPlayer(int playerIndex, String name, String rank, String suit);

    void showWinner(String winnerText);

    void promptForNewGame();

    void showTieBreak();
}
