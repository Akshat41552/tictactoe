public class TicTacToe_uc5 {

    // Method to validate move
    public static boolean isValidMove(char[][] board, int row, int col) {

        // Boundary checking
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // Check if cell is empty
        if (board[row][col] != '-') {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {

        // Sample board
        char[][] board = {
            {'-', '-', '-'},
            {'-', 'X', '-'},
            {'-', '-', '-'}
        };

        int row = 1;
        int col = 1; // Already occupied

        if (isValidMove(board, row, col)) {
            System.out.println("Move is valid. You can place your mark.");
        } else {
            System.out.println("Invalid move! Try again.");
        }
    }
}