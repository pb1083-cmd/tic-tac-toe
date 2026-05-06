/**
 * TicTacToe
 * UC6 places a player's symbol on the board at the given position.
 * This use case focuses on updating game state.
 */
public class TicTacToe {

    static char[][] board = new char[3][3];

    /**
     * Entry point of the program. Places a sample move
     * and prints the updated cell value.
     */
    public static void main(String[] args) {

        // Initialize board with empty spaces
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        // Place a move
        placeMove(0, 0, 'X');

        // Print updated cell
        System.out.println(board[0][0]);

        // Optional: print full board
        printBoard();
    }

    /**
     * Updates the board by placing the given symbol
     * at the specified row and column.
     * Input: Row, Column, Symbol
     */
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // Helper method to display the board
    static void printBoard() {
        System.out.println("Current Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}