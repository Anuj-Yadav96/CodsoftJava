import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        // Settings & Score tracking variables
        int minRange = 1;
        int maxRange = 100;
        int maxAttempts = 7; // 5. Limit the number of attempts
        int roundsWon = 0;
        int totalScore = 0; // Calculated based on remaining attempts per win
        int roundNumber = 1;
        
        System.out.println("=================================================");
        System.out.println("        Welcome to the Ultimate Number Game!     ");
        System.out.println("=================================================");
        System.out.println("Rules: Guess the secret number between " + minRange + " and " + maxRange + ".");
        System.out.println("You have exactly " + maxAttempts + " attempts per round.");
        
        boolean playAgain = true;
        
        // 6. Loop for multiple rounds
        while (playAgain) {
            System.out.println("\n--- ROUND " + roundNumber + " ---");
            
            // 1. Create a secret number within the specified range
            int secretNumber = random.nextInt((maxRange - minRange) + 1) + minRange;
            int attemptsTaken = 0;
            boolean guessedCorrectly = false;
            
            // 4 & 5. Repeat until user guesses correctly or runs out of attempts
            while (attemptsTaken < maxAttempts) {
                // 2. Prompt user for their guess
                System.out.print("Attempt (" + (attemptsTaken + 1) + "/" + maxAttempts + "). Enter your guess: ");
                int userGuess = scanner.nextInt();
                attemptsTaken++;
                
                // 3. Compare the user's guess and provide feedback
                if (userGuess == secretNumber) {
                    System.out.println("🎉 Correct! You've guessed the secret number in " + attemptsTaken + " attempts.");
                    guessedCorrectly = true;
                    roundsWon++;
                    
                    // 7. Score Calculation: More remaining attempts = higher score reward
                    int pointsEarned = (maxAttempts - attemptsTaken) + 10; 
                    totalScore += pointsEarned;
                    System.out.println("Points earned this round: " + pointsEarned);
                    break;
                } else if (userGuess > secretNumber) {
                    System.out.println("Too high! Try a lower number.");
                } else {
                    System.out.println("Too low! Try a higher number.");
                }
            }
            
            if (!guessedCorrectly) {
                System.out.println("\n💥 Out of attempts! The correct secret number was: " + secretNumber);
            }
            
            // 7. Display active scores
            System.out.println("Current Standings -> Rounds Won: " + roundsWon + " | Total Score: " + totalScore);
            
            // 6. Ask the user if they want to play another round
            System.out.print("\nDo you want to play another round? (yes/no): ");
            String userInput = scanner.next().trim().toLowerCase();
            
            if (userInput.equals("yes") || userInput.equals("y")) {
                roundNumber++;
            } else {
                playAgain = false;
            }
        }
        
        // Final Summary Display
        System.out.println("\n=================================================");
        System.out.println("                GAME OVER!                       ");
        System.out.println("=================================================");
        System.out.println("Total Rounds Played: " + roundNumber);
        System.out.println("Rounds Won         : " + roundsWon);
        System.out.println("Final Score        : " + totalScore + " pts");
        System.out.println("Thanks for playing! See you next time.");
        
        scanner.close();
    }
}