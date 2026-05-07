public class TicTacToe_uc10 {

    // Method to check draw
    public static boolean checkDraw(char[][] board) {

        // Traverse the entire board
        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                // If any empty cell exists,
                // game is not a draw
                if (board[i][j] == '-') {
                    return false;
                }
            }
        }

        // No empty cells found
        return true;
    }

    // Method to print board
    public static void printBoard(char[][] board) {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(board[i][j] + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        // Sample board representing draw
        char[][] board = {
            {'X', 'O', 'X'},
            {'X', 'O', 'O'},
            {'O', 'X', 'X'}
        };

        printBoard(board);

        // Check draw condition
        if (checkDraw(board)) {
            System.out.println("Game Draw!");
        } else {
            System.out.println("Moves still remaining.");
        }
    }
}
