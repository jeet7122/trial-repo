package org.example;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        String[] words = {"cow", "cat", "dog", "horse", "snake" };
        char userInput = ' ';
        boolean play = true;
        Scanner keyboard = new Scanner(System.in);

        while(play){
            char [] hiddenWord = words[random.nextInt(words.length)].toCharArray();
            char[] coveredWord = "*".repeat(hiddenWord.length).toCharArray();
            userInput = keyboard.next().charAt(0);
            for(int i = 0; i < hiddenWord.length; i++){
                if(hiddenWord[i] == userInput){
                    coveredWord[i] = userInput;
                }
                else {
                    System.out.println("Invalid character");
                }
            }
            if (Arrays.equals(coveredWord, hiddenWord)) {
                System.out.println("Your words are correct");
                userInput = keyboard.next("Do you want to play again? (Y/N)").charAt(0);
                if(userInput == 'N'){
                    play = false;
                    break;
                }
            }


        }
    }
}