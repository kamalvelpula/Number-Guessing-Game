package com.numbergame;

import java.util.Scanner;

public class NumberGuessingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GameEngine engine = new GameEngine(sc);
        int totalScore = 0;

        System.out.println("===== Number Guessing Game =====");

        boolean again = true;
        while (again) {
            engine.chooseDifficulty();
            totalScore += engine.playRound();

            System.out.println("\nTotal Score: " + totalScore);
            System.out.print("Play again? (y/n): ");
            String ans = sc.nextLine().trim().toLowerCase();
            again = ans.startsWith("y");
        }

        System.out.println("\nThanks for playing! Final Score: " + totalScore);
        sc.close();
    }
}