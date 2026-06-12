import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int randomNumber = random.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;

        System.out.println("==============================");
        System.out.println("   Welcome to Number Guessing Game!");
        System.out.println("   Guess a number between 1 and 100");
        System.out.println("==============================");

        while (guess != randomNumber) {
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();
            attempts++;

            if (guess < randomNumber) {
                System.out.println("Too Low! Try higher.");
            } else if (guess > randomNumber) {
                System.out.println("Too High! Try lower.");
            } else {
                System.out.println("🎉 Correct! You guessed it in " + attempts + " attempts!");
            }
        }

        scanner.close();
    }
}