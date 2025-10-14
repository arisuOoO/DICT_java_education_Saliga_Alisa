package Hangman;

import java.util.Scanner;
import java.util.Random;
import java.util.HashSet;

public class Hangman {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("HANGMAN");

        // Список слів
        String[] words = {"python", "java", "javascript", "kotlin"};

        while (true) {
            // Меню
            System.out.print("Type \"play\" to play the game, \"exit\" to quit: > ");
            String menuChoice = scanner.nextLine().trim();

            if(menuChoice.equals("exit")) {
                break; // вихід з гри
            } else if(!menuChoice.equals("play")) {
                continue; // повторити запит
            }

            // Випадкове слово для гри
            String secretWord = words[random.nextInt(words.length)];

            // Масив для відображення стану слова
            char[] display = new char[secretWord.length()];
            for(int i = 0; i < display.length; i++) {
                display[i] = '-';
            }

            int lives = 8; // 8 життів
            HashSet<Character> guessedLetters = new HashSet<>();

            // Гра по літерах
            while(lives > 0) {
                System.out.println(display);

                System.out.print("Input a letter: > ");
                String input = scanner.nextLine().trim();

                // Перевірка на одну літеру
                if(input.length() != 1) {
                    System.out.println("You should input a single letter");
                    continue;
                }

                char guessedLetter = input.charAt(0);

                // Перевірка на малу англійську літеру
                if(guessedLetter < 'a' || guessedLetter > 'z') {
                    System.out.println("Please enter a lowercase English letter");
                    continue;
                }

                // Перевірка на повторну букву
                if(guessedLetters.contains(guessedLetter)) {
                    System.out.println("You've already guessed this letter");
                    continue;
                }

                guessedLetters.add(guessedLetter);
                boolean found = false;

                // Оновлюємо display, якщо буква є в слові
                for(int i = 0; i < secretWord.length(); i++) {
                    if(secretWord.charAt(i) == guessedLetter) {
                        display[i] = guessedLetter;
                        found = true;
                    }
                }

                if(!found) {
                    System.out.println("That letter doesn't appear in the word");
                    lives--;
                }

                // Перевірка на перемогу
                boolean complete = true;
                for(char c : display) {
                    if(c == '-') {
                        complete = false;
                        break;
                    }
                }

                if(complete) {
                    System.out.println(display);
                    System.out.println("You guessed the word " + secretWord + "!");
                    System.out.println("You survived!");
                    break;
                }
            }

            if(lives == 0) {
                System.out.println("You lost!");
            }
        }

        scanner.close();
    }
}
