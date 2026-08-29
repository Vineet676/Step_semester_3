package controlflow.assigment_problems;

public class GuessTheNumberGame {

    public void guessTheNumber(int secretNumber, int maxTries, int[] guesses) {
        int attempts = 0;
        boolean guessed = false;
        int i = 0;

        while (attempts < maxTries && i < guesses.length && !guessed) {
            int guess = guesses[i];
            if (guess > secretNumber) {
                System.out.println("Too high");
            } else if (guess < secretNumber) {
                System.out.println("Too low");
            } else {
                System.out.println("Correct! You guessed it");
                guessed = true;
                break;
            }
            attempts++;
            i++;
        }

        if (!guessed) {
            // If we used up allowed attempts or ran out of guesses without a correct guess
            if (attempts >= maxTries || i >= guesses.length) {
                System.out.println("Out of tries — the number was " + secretNumber);
            }
        }
    }

    public static void main(String[] args) {
        GuessTheNumberGame game = new GuessTheNumberGame();

        // Test case 1
        int secret1 = 42;
        int maxTries1 = 4;
        int[] guesses1 = {20, 60, 42};
        game.guessTheNumber(secret1, maxTries1, guesses1);
        // Expected:
        // Too low
        // Too high
        // Correct! You guessed it

        // Test case 2
        int secret2 = 42;
        int maxTries2 = 2;
        int[] guesses2 = {10, 15};
        game.guessTheNumber(secret2, maxTries2, guesses2);
        // Expected:
        // Too low
        // Too low
        // Out of tries — the number was 42
    }
}
