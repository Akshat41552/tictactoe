import java.util.Random;

public class TicTacToe_uc2 {

    public static void main(String[] args) {

        // Game state variables
        char player1Symbol;
        char player2Symbol;
        int currentPlayer;

        // Random number generator for toss
        Random rand = new Random();
        int toss = rand.nextInt(2); // 0 or 1

        // Conditional logic based on toss
        if (toss == 0) {
            currentPlayer = 1;
            player1Symbol = 'X';
            player2Symbol = 'O';
        } else {
            currentPlayer = 2;
            player1Symbol = 'O';
            player2Symbol = 'X';
        }

        // Display results
        System.out.println("Toss Result: Player " + currentPlayer + " starts!");

        System.out.println("Player 1 Symbol: " + player1Symbol);
        System.out.println("Player 2 Symbol: " + player2Symbol);

        System.out.println("Current Player: Player " + currentPlayer);
    }
}
