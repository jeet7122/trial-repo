package org.example;

import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Game {
    static Random random = new Random();
    static String[] words = {"cow", "cat", "dog", "horse", "snake"};

    public static void main(String[] args) {
        game();

    }

    static void game() {
        Scanner keyboard = new Scanner(System.in);
        boolean play = true;
        String hiddenWord = words[random.nextInt(words.length)];
        System.out.println(hiddenWord);
        String coveredWord = "*".repeat(hiddenWord.length());
        char[] coveredWordChars = coveredWord.toCharArray();
        int wrongGuesses = 0;

        while (play) {
            System.out.println(coveredWord + " (Guess your letters): ");

            char userInput = keyboard.next().charAt(0);
            if(!hiddenWord.contains(String.valueOf(userInput))){
                wrongGuesses++;
                System.out.println("Wrong guesses: " + wrongGuesses);
            }
            for (int i = 0; i < hiddenWord.length(); i++) {
                if (hiddenWord.charAt(i) == userInput) {
                    coveredWordChars[i] = userInput;
                    coveredWord = new String(coveredWordChars);

                }

            }
            if (coveredWord.equals(hiddenWord)) {
                System.out.println("Your letters are correct: " + coveredWord);
                System.out.println("Total Wrong Guesses: " + wrongGuesses);
                System.out.println("Do you want to play again? (Y/N)");
                char ques = keyboard.next().charAt(0);
                if (ques == 'N' || ques == 'n') {
                    play = false;
                }
                else {
                    game();
                    wrongGuesses = 0;
                }
            }
        }
    }
}