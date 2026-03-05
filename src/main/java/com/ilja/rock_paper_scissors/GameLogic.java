package com.ilja.rock_paper_scissors;
import java.util.Scanner;

public class GameLogic {
    public static final int ROCK = 1;
    public static final int PAPER = 2;
    public static final int SCISSORS = 3;
    public static final int EXIT = 0;

    private static final String[] MOVE_NAMES = {"", "Камень", "Бумага", "Ножницы"};
    private static final int MIN_MOVE = 1;
    private static final int MAX_MOVE = 3;

    private int playerScore;
    private int computerScore;

    private final Field field;

    public GameLogic() {
        this.playerScore = 0;
        this.computerScore = 0;
        this.field = new Field();
    }

    public boolean isValidMove(int move) {
        return move >= MIN_MOVE && move <= MAX_MOVE;
    }

    public int generateComputerMove() {
        return (int) (Math.random() * 3) + 1;
    }

    public int getWinner(int playerMove, int computerMove) {
        if (playerMove == computerMove) return 0;

        return switch (playerMove) {
            case ROCK -> (computerMove == SCISSORS) ? 1 : 2;
            case PAPER -> (computerMove == ROCK) ? 1 : 2;
            case SCISSORS -> (computerMove == PAPER) ? 1 : 2;
            default -> -1;
        };
    }

    public String getMoveName(int move) {
        return (move >= MIN_MOVE && move <= MAX_MOVE) ? MOVE_NAMES[move] : "Неизвестно";
    }

    public String getResultMessage(int result) {
        return switch (result) {
            case 1 -> "Вы победили!";
            case 2 -> "Вы проиграли!";
            default -> "Ничья!";
        };
    }

    public void updateScore(int result) {
        if (result == 1) {
            this.playerScore++;
        } else if (result == 2) {
            this.computerScore++;
        }
    }

    public int getPlayerScore() { return playerScore; }
    public int getComputerScore() { return computerScore; }

    public Field getField() { return field; }

    public int processTurn(int playerMove) {
        int computerMove = generateComputerMove();
        int result = getWinner(playerMove, computerMove);
        field.setMoves(playerMove, computerMove);
        updateScore(result);
        return result;
    }

    public void reset() {
        this.playerScore = 0;
        this.computerScore = 0;
        this.field.setMoves(0, 0);
    }

    public void run(Scanner scanner) {
        System.out.println("=== Камень, Ножницы, Бумага ===");
        System.out.println("Правила: 1 - Камень, 2 - Бумага, 3 - Ножницы");
        System.out.println("Введите 0 для выхода.\n");

        while (true) {
            System.out.print("Ваш ход (1-3): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Ошибка: Введите цифру.");
                scanner.next();
                continue;
            }

            int playerMove = scanner.nextInt();

            if (playerMove == EXIT) break;

            if (!isValidMove(playerMove)) {
                System.out.println("Ошибка: Введите число от 1 до 3.");
                continue;
            }

            int result = processTurn(playerMove);
            System.out.println(getResultMessage(result));

            System.out.println(field.toString(
                    getMoveName(field.getLastPlayerMove()),
                    getMoveName(field.getLastComputerMove())
            ));
            System.out.println("Счёт (Вы : ПК) -> " + playerScore + " : " + computerScore + "\n");
        }

        System.out.println("Игра окончена. Спасибо за игру!");
    }
}