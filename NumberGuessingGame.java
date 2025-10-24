import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    private static final int MIN_RANGE = 1;
    private static final int MAX_RANGE = 100;
    private static final int MAX_ATTEMPTS = 7;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int totalRounds = 0;
        int roundsWon = 0;
        boolean playAgain;

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("Try to guess the number between " + MIN_RANGE + " and " + MAX_RANGE + ".");

        do {
            totalRounds++;
            int targetNumber = random.nextInt(MAX_RANGE - MIN_RANGE + 1) + MIN_RANGE;
            int attemptsLeft = MAX_ATTEMPTS;
            boolean hasWon = false;

            System.out.println("\nRound " + totalRounds + ": You have " + MAX_ATTEMPTS + " attempts.");

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess (" + attemptsLeft + " attempts left): ");
                int guess;
                try {
                    guess = scanner.nextInt();
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter a number between " + MIN_RANGE + " and " + MAX_RANGE + ".");
                    scanner.nextLine(); // Clear invalid input
                    continue;
                }

                attemptsLeft--;

                if (guess < MIN_RANGE || guess > MAX_RANGE) {
                    System.out.println("Please enter a number between " + MIN_RANGE + " and " + MAX_RANGE + ".");
                } else if (guess == targetNumber) {
                    hasWon = true;
                    roundsWon++;
                    int score = calculateScore(attemptsLeft);
                    System.out.println("Congratulations! You guessed the number " + targetNumber + " correctly!");
                    System.out.println("Score for this round: " + score + " points");
                    break;
                } else if (guess < targetNumber) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }
            }

            if (!hasWon) {
                System.out.println("Game Over! The number was " + targetNumber + ".");
            }

            System.out.println("Current score: " + roundsWon + " out of " + totalRounds + " rounds won.");
            System.out.print("Would you like to play another round? (yes/no): ");
            scanner.nextLine(); // Clear buffer
            playAgain = scanner.nextLine().trim().toLowerCase().startsWith("y");
        } while (playAgain);

        System.out.println("\nFinal Score: " + roundsWon + " out of " + totalRounds + " rounds won.");
        System.out.println("Thank you for playing!");
        scanner.close();
    }

    private static int calculateScore(int attemptsLeft) {
        // Score is based on remaining attempts (more attempts left = higher score)
        return (attemptsLeft + 1) * 10;
    }
}