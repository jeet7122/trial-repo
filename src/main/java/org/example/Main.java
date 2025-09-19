package org.example;

import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        String[] words = {"cow", "cat", "dog", "horse", "snake" };
        char userInput = ' ';

        while(userInput != 'N'){
            char [] hiddenWord = words[random.nextInt(words.length)].toCharArray();
            String coveredWord = "*".repeat(hiddenWord.length);
            
        }
    }
}