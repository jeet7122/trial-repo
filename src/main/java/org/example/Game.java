package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Game {
    static Random random = new Random();
    //loads data from files
    String[] fruits = ReadData("C:\\Users\\jeett\\OneDrive\\Desktop\\Labs\\Lab1\\src\\main\\resources\\fruits.txt");
    String [] animals = ReadData("C:\\Users\\jeett\\OneDrive\\Desktop\\Labs\\Lab1\\src\\main\\resources\\animals.txt");
    String [] languages = ReadData("C:\\Users\\jeett\\OneDrive\\Desktop\\Labs\\Lab1\\src\\main\\resources\\languages.txt");


    public static void main(String[] args) {
        Game  game = new Game();
        game.game();
    }

    //Method to read and split it to array
    static String[] ReadData(String uri){
        File file = new File(uri);
        String[] dataArray = null;
        try (Scanner scanner = new Scanner(file)){
            while (scanner.hasNextLine()) {
                String data = scanner.nextLine();
                dataArray = data.split(", ");
                //Testing purposes
                System.out.println(Arrays.toString(dataArray));
            }
        }
        catch (FileNotFoundException e){
            System.out.println("File not found" + e.getMessage());
        }
        return dataArray;
    }

    //Actual game logic
     void game() {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Welcome to the game of choice!");
        System.out.println("""
                Which game would you like to play?
                1. Guess a Fruit
                2. Guess an Animal
                3. Guess a coding language
                """);
        int choice = keyboard.nextInt();
        String hiddenWord = switch (choice) {
            case 1 -> fruits[random.nextInt(fruits.length)];
            case 2 -> animals[random.nextInt(animals.length)];
            case 3 -> languages[random.nextInt(languages.length)];
            default -> "";
        };

        boolean play = true;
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
            if (coveredWord.contains(String.valueOf(userInput))) {
                System.out.println("You already guessed it!");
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