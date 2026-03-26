import java.util.Scanner;
import java.util.Random;

public class GuessGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int number = rand.nextInt(100) + 1; // Random number between 1-100
        int guess = 0;
        int count = 0;

        System.out.println("=== Number Guessing Game ===");
        System.out.println("I have selected a number between 1 and 100.");

        while (guess != number) {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            count++;

            if (guess > number) {
                System.out.println("Too High!");
            } 
            else if (guess < number) {
                System.out.println("Too Low!");
            } 
            else {
                System.out.println("🎉 Congratulations! You guessed correctly.");
                System.out.println("Total guesses: " + count);
            }
        }

        sc.close();
    }
}
