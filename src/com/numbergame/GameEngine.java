package com.numbergame;

import java.util.Random;
import java.util.Scanner;

public class GameEngine {
    private final Scanner sc;
    private final Random rand;

    private int secret;
    private int maxAttempts;
    private int maxNumber;

    public GameEngine(Scanner sc) {
        this.sc = sc;
        this.rand = new Random();
    }

    /** Select difficulty and initialize game config */
    public void chooseDifficulty() {
        System.out.println("\n=== Choose Difficulty ===");
        System.out.println("1) Easy   (1–50, 10 attempts)");
        System.out.println("2) Medium (1–100, 7 attempts)");
        System.out.println("3) Hard   (1–200, 5 attempts)");
        System.out.print("Enter choice: ");

        int ch = readIntSafe();
        switch (ch) {
            case 1:  maxNumber = 50;  maxAttempts = 10; break;
            case 2:  maxNumber = 100; maxAttempts = 7;  break;
            case 3:  maxNumber = 200; maxAttempts = 5;  break;
            default: System.out.println("Invalid -> defaulting to Medium.");
                     maxNumber = 100; maxAttempts = 7;
        }
        secret = rand.nextInt(maxNumber) + 1; // 1..maxNumber
    }

    /** Main round loop, returns score for the round */
    public int playRound() {
        System.out.println("\nI picked a number between 1 and " + maxNumber + ".");
        System.out.println("You have " + maxAttempts + " attempts. Good luck!");
        int attemptsUsed = 0;

        while (attemptsUsed < maxAttempts) {
            System.out.print("Guess #" + (attemptsUsed + 1) + ": ");
            int guess = readIntSafe();
            attemptsUsed++;

            if (guess == secret) {
                System.out.println(" Correct! You found it in " + attemptsUsed + " attempts.");
                // Simple score: more remaining attempts => higher score
                int score = (maxAttempts - attemptsUsed + 1) * 10;
                System.out.println("Score this round: " + score);
                return score;
            } else if (guess < secret) {
                System.out.println("Too low ");
            } else {
                System.out.println("Too high ");
            }

            // small hint zone:
            int diff = Math.abs(secret - guess);
            if (diff <= maxNumber / 20) {
                System.out.println(" Very close!");
            } else if (diff <= maxNumber / 10) {
                System.out.println(" Getting warmer.");
            }
        }

        System.out.println(" Out of attempts. The number was: " + secret);
        System.out.println("Score this round: 0");
        return 0;
    }

    private int readIntSafe() {
        while (true) {
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }
}
