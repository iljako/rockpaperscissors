package com.ilja.rock_paper_scissors;

import java.util.Scanner;

public class GameRunner {
    public static void main(String[] args) {
        GameLogic game = new GameLogic();
        Scanner scanner = new Scanner(System.in);
        game.run(scanner);
    }
}