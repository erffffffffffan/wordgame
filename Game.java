import java.util.Scanner;
import java.util.Random;

public class Game {

    private Word word;
    private int lives;
    private int score;

    public Game() {
        String[] words = {"java", "computer", "university", "programming"};
        Random random = new Random();
        String selectedWord = words[random.nextInt(words.length)];

        word = new Word(selectedWord);
        lives = 6;
        score = 0;
    }

    public void start() {
        Scanner input = new Scanner(System.in);

        System.out.println("Word Guess Game (Score Mode)");

        while (lives > 0 && !word.isComplete()) {
            System.out.println("\nWord: " + word.getProgress());
            System.out.println("Lives: " + lives + " | Score: " + score);
            System.out.print("Enter a letter: ");

            char letter = input.next().toLowerCase().charAt(0);

            if (word.guess(letter)) {
                score += 10;
                System.out.println("Correct! +10 points");
            } else {
                lives--;
                score -= 5;
                System.out.println("Wrong! -5 points");
            }
        }

        if (word.isComplete()) {
            score += 20;
            System.out.println("\nYou won!");
        } else {
            System.out.println("\nGame Over!");
        }

        System.out.println("Word was: " + word.getWord());
        System.out.println("Final Score: " + score);
    }
}