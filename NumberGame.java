import java.util.Random;
import java.util.Scanner;
public class NumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int rounds = 3;
        int totalScore = 0;
        System.out.println("===== NUMBER GUESSING GAME =====");
        for (int round = 1; round <= rounds; round++) {
            int number = random.nextInt(100) + 1; 
            int maxAttempts = 7;
            int attempts = 0;
            boolean guessed = false;
            System.out.println("\nRound " + round);
            System.out.println("I have selected a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts.");
            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                if (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid number.");
                    sc.next();
                    continue;
                }
                int guess = sc.nextInt();
                attempts++;
                if (guess == number) {
                    int score = (maxAttempts - attempts + 1) * 10;
                    totalScore += score;

                    System.out.println("Correct! You guessed the number.");
                    System.out.println("Attempts used: " + attempts);
                    System.out.println("Round score: " + score);

                    guessed = true;
                    break;
                } 
                else if (guess < number) {
                    System.out.println("Too low! Try a higher number.");
                } 
                else {
                    System.out.println("Too high! Try a lower number.");
                }

                System.out.println("Attempts remaining: "
                        + (maxAttempts - attempts));
            }

            if (!guessed) {
                System.out.println("You have used all your attempts.");
                System.out.println("The correct number was: " + number);
            }
        }

        System.out.println("\n===== GAME OVER =====");
        System.out.println("Final Score: " + totalScore);
        System.out.println("Thank you for playing!");

        sc.close();
    }
}