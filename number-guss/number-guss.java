import java.util.Random;
import java.util.Scanner;

public class NumberGuess {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();

    // Plays one round. Returns the number of attempts used if won, or -1 if lost.
    static int playRound(int low, int high, int maxAttempts) {
        int secret = random.nextInt(high - low + 1) + low;
        System.out.println("\nI'm thinking of a number between " + low + " and " + high + ".");
        System.out.println("You have " + maxAttempts + " attempts.\n");

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            int guess = readGuess(attempt, maxAttempts, low, high);

            if (guess == secret) {
                System.out.println("Correct! You guessed it in " + attempt + " attempt(s).");
                return attempt;
            } else if (guess > secret) {
                System.out.println("Too high!");
            } else {
                System.out.println("Too low!");
            }
        }

        System.out.println("Out of attempts! The number was " + secret + ".");
        return -1;
    }

    // Keeps asking until the user enters a valid number within the range.
    /**
     * @param attempt
     * @param maxAttempts
     * @param low
     * @param high
     * @return
     */
    static int readGuess(int attempt, int maxAttempts, int low, int high) {
        while (true) {
            System.out.print("Attempt " + attempt + "/" + maxAttempts + " - Your guess: ");
            String input = scanner.nextLine().trim();
            try {
                int guess = Integer.parseInt(input);
                if (guess >= low && guess <= high)
                     {
                    return guess;
                }
                System.out.println("Please enter a number between " + low + " and " + high + ".");
            } catch (NumberFormatException e) {
                System.out.println("That's not a valid number. Try again.");
            }
        }
    }

    public static void main(String[] args) {
        int low = 1;
        int high = 100;
        int maxAttempts = 7;

        int roundsPlayed = 0;
        int roundsWon = 0;
        int totalScore = 0;

        System.out.println("=== Number Guessing Game ===");

        while (true) {
            int result = playRound(low, high, maxAttempts);
            roundsPlayed++;

            if (result != -1) {
                roundsWon++;
                // Fewer attempts = higher score
                int roundScore = (maxAttempts - result + 1) * 10;
                totalScore += roundScore;
                System.out.println("Round score: " + roundScore);
            }

            System.out.println("\n--- Stats ---");
            System.out.println("Rounds played: " + roundsPlayed);
            System.out.println("Rounds won:    " + roundsWon);
            System.out.println("Total score:   " + totalScore);

            System.out.print("\nPlay again? (y/n): ");
            String again = scanner.nextLine().trim().toLowerCase();
            if (!again.equals("y")) {
                System.out.println("\nThanks for playing! Final score: " + totalScore);
                break;
            }
        }

        scanner.close();
    }
}
