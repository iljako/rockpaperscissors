package com.ilja.rock_paper_scissors;

public class Field {
    private int lastPlayerMove;
    private int lastComputerMove;

    public Field() {
        this.lastPlayerMove = 0;
        this.lastComputerMove = 0;
    }

    public void setMoves(int playerMove, int computerMove) {
        this.lastPlayerMove = playerMove;
        this.lastComputerMove = computerMove;
    }

    public int getLastPlayerMove() { return lastPlayerMove; }
    public int getLastComputerMove() { return lastComputerMove; }

    public String toString() {
        return String.format(
                "\n--- Игровое поле ---\n" +
                        "Ваш ход: %d\n" +
                        "Ход ПК:  %d\n" +
                        "--------------------\n",
                lastPlayerMove, lastComputerMove
        );
    }

    public String toString(String playerMoveName, String computerMoveName) {
        return String.format(
                "\n--- Игровое поле ---\n" +
                        "Ваш ход: %s\n" +
                        "Ход ПК:  %s\n" +
                        "--------------------\n",
                playerMoveName, computerMoveName
        );
    }
}