package com.r304.cardgame.view;

import java.util.Scanner;
import com.r304.cardgame.controller.GameController;

public class CommandLineView implements GameViewable {
    private GameController controller;
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void setController(GameController controller) {
        this.controller = controller;
    }

    @Override
    public void promptForPlayerName() {
        System.out.println("Enter player names (max 5). Type 'start' to deal cards.");
    }

    @Override
    public void showPlayerName(int playerIndex, String name) {
        System.out.println("[" + playerIndex + "] Player added: " + name);
    }

    @Override
    public void showFaceDownCardForPlayer(int playerIndex, String name) {
        System.out.println("[" + name + "] [][]");
    }

    @Override
    public void promptForFlip() {
        System.out.println("Press ENTER to reveal cards...");
    }

    @Override
    public void showCardForPlayer(int playerIndex, String name, String rank, String suit) {
        System.out.println("[" + name + "] [" + rank + ":" + suit + "]");
    }

    @Override
    public void showWinner(String winnerText) {
        System.out.println(winnerText);
    }

    @Override
    public void promptForNewGame() {
        System.out.println("Press ENTER to start new round (cards re-dealt)...");
    }

    @Override
    public void showTieBreak() {
        System.out.println("Tie detected (same rank & suit value).");
    }

    // boucle d'entrée simple
    public void startInputLoop() {
        promptForPlayerName();
        while (true) {
            String line = scanner.nextLine().trim();
            controller.handleInput(line);
        }
    }
}