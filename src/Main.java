import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String playAgain = "yes";
        int bestScore = Integer.MAX_VALUE;

        System.out.println("==============================");
        System.out.println("  Welcome to Number Guessing Game!");
        System.out.println("  Guess a number between 1 and 100");
        System.out.println("==============================");

        while (playAgain.equalsIgnoreCase("yes")) {
            int randomNumber = random.nextInt(100) + 1;
            int guess = 0;
            int attempts = 0;

            while (guess != randomNumber) {
                System.out.print("Enter your guess: ");
                guess = scanner.nextInt();
                attempts++;

                if (guess < randomNumber) {
                    System.out.println("Too Low! Try higher.");
                } else if (guess > randomNumber) {
                    System.out.println("Too High! Try lower.");
                } else {
                    System.out.println("Correct! You guessed it in " + attempts + " attempts!");

                    // Check best score
                    if (attempts < bestScore) {
                        bestScore = attempts;
                        System.out.println("New Best Score: " + bestScore + " attempts!");
                    } else {
                        System.out.println("Your Best Score: " + bestScore + " attempts!");
                    }
                }
            }

            System.out.print("Play again? (yes/no): ");
            scanner.nextLine();
            playAgain = scanner.nextLine();
        }

        System.out.println("Thanks for playing! Your Best Score was: " + bestScore + " attempts!");
        scanner.close();
    }
}