import java.util.Random;

public class TicTacToe_uc7 {

    // Method to print the board
    public static void printBoard(char[][] board) {

        System.out.println("Current Tic-Tac-Toe Board:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Convert slot number to row and column
    public static int[] convertSlotToIndex(int slot) {

        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;

        return new int[]{row, col};
    }

    // Validate move
    public static boolean isValidMove(char[][] board, int row, int col) {

        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        return board[row][col] == '-';
    }

    // Place symbol on board
    public static void placeMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // Computer generates random valid move
    public static void computerMove(char[][] board, char computerSymbol) {

        Random rand = new Random();

        int slot;
        int row;
        int col;

        // Keep generating until a valid move is found
        while (true) {

            slot = rand.nextInt(9) + 1; // Random slot between 1 and 9

            int[] position = convertSlotToIndex(slot);

            row = position[0];
            col = position[1];

            // Check validity
            if (isValidMove(board, row, col)) {

                // Place computer symbol
                placeMove(board, row, col, computerSymbol);

                System.out.println("Computer selected slot: " + slot);

                break;
            }
        }
    }

    public static void main(String[] args) {

        // Initialize board
        char[][] board = {
            {'X', '-', '-'},
            {'-', 'O', '-'},
            {'-', '-', '-'}
        };

        // Display board before move
        System.out.println("Before Computer Move:");
        printBoard(board);

        // Computer move
        computerMove(board, 'O');

        // Display updated board
        System.out.println("\nAfter Computer Move:");
        printBoard(board);
    }
}