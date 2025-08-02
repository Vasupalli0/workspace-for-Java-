import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Number Guessing game
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int guess;
        int attempts = 0;
        int randomNumber = random.nextInt(1, 19);

        System.out.println("Welcome to number guessing game");
        System.out.println("Guess a number between 1 and 19");
        // The good part
        do {
            System.out.println("Enter your guess:");
            guess = scanner.nextInt();
            attempts++;
            if (guess < randomNumber) {
                System.out.println("Your guess is too low");
            } else if (guess > randomNumber) {
                System.out.println("Your guess is too high");
            }
        } while (guess != randomNumber);

        System.out.println("You won in " + attempts + " attempts!");
        scanner.close();
    }
}
// thats it!
