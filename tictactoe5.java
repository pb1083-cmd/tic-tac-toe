static boolean isValidMove(int row, int col) {

    // Check if row and column are within bounds (0 to 2)
    if (row < 0 || row >= 3 || col < 0 || col >= 3) {
        return false;
    }

    // Check if the cell is empty
    if (board[row][col] != ' ') {
        return false;
    }

    return true;
}