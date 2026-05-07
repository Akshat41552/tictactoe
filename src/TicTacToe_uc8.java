import java.util.Random;
import java.util.Scanner;

public class TicTacToe_uc8 {

    // Print board
    public static void printBoard(char[][] board) {

        System.out.println();

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }

            System.out.println();
        }

        System.out.println();
    }

    // Convert slot to row and column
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

    // Place move
    public static void placeMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // Check win
    public static boolean checkWin(char[][] board, char symbol) {

        // Rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol &&
                board[i][1] == symbol &&
                board[i][2] == symbol) {
                return true;
            }
        }

        // Columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == symbol &&
                board[1][j] == symbol &&
                board[2][j] == symbol) {
                return true;
            }
        }

        // Diagonals
        if (board[0][0] == symbol &&
            board[1][1] == symbol &&
            board[2][2] == symbol) {
            return true;
        }

        if (board[0][2] == symbol &&
            board[1][1] == symbol &&
            board[2][0] == symbol) {
            return true;
        }

        return false;
    }

    // Check draw
    public static boolean checkDraw(char[][] board) {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (board[i][j] == '-') {
                    return false;
                }
            }
        }

        return true;
    }

    // Computer move
    public static void computerMove(char[][] board, char computerSymbol) {

        Random rand = new Random();

        while (true) {

            int slot = rand.nextInt(9) + 1;

            int[] position = convertSlotToIndex(slot);

            int row = position[0];
            int col = position[1];

            if (isValidMove(board, row, col)) {

                placeMove(board, row, col, computerSymbol);

                System.out.println("Computer selected slot: " + slot);

                break;
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Initialize board
        char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
        };

        char playerSymbol = 'X';
        char computerSymbol = 'O';

        boolean gameOver = false;

        System.out.println("=== TIC TAC TOE ===");

        // Main game loop
        while (!gameOver) {

            // Display board
            printBoard(board);

            // ----- PLAYER TURN -----
            int slot;

            while (true) {

                System.out.print("Enter slot (1-9): ");
                slot = sc.nextInt();

                int[] position = convertSlotToIndex(slot);

                int row = position[0];
                int col = position[1];

                if (isValidMove(board, row, col)) {

                    placeMove(board, row, col, playerSymbol);

                    break;
                } else {
                    System.out.println("Invalid move! Try again.");
                }
            }

            // Check player win
            if (checkWin(board, playerSymbol)) {

                printBoard(board);

                System.out.println("Player wins!");

                gameOver = true;

                break;
            }

            // Check draw
            if (checkDraw(board)) {

                printBoard(board);

                System.out.println("Game Draw!");

                gameOver = true;

                break;
            }

            // ----- COMPUTER TURN -----
            computerMove(board, computerSymbol);

            // Check computer win
            if (checkWin(board, computerSymbol)) {

                printBoard(board);

                System.out.println("Computer wins!");

                gameOver = true;

                break;
            }

            // Check draw
            if (checkDraw(board)) {

                printBoard(board);

                System.out.println("Game Draw!");

                gameOver = true;
            }
        }

        sc.close();
    }
}