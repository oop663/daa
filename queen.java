public class queen {

    static int solutions = 0;

    static boolean isSafe(int[][] board, int row,
                          int col, int n) {

        // Check upper column
        for (int i = 0; i < row; i++) {

            if (board[i][col] == 1) {
                return false;
            }
        }

        // Check upper-left diagonal
        for (int i = row - 1, j = col - 1;
             i >= 0 && j >= 0; i--, j--) {

            if (board[i][j] == 1) {
                return false;
            }
        }

        // Check upper-right diagonal
        for (int i = row - 1, j = col + 1;
             i >= 0 && j < n; i--, j++) {

            if (board[i][j] == 1) {
                return false;
            }
        }

        return true;
    }

    static void solve(int[][] board, int row, int n) {

        // Base condition
        if (row == n) {

            solutions++;

            System.out.println("Solution " + solutions);

            printBoard(board, n);

            return;
        }

        for (int col = 0; col < n; col++) {

            if (isSafe(board, row, col, n)) {

                // Place queen
                board[row][col] = 1;

                // Place queen in next row
                solve(board, row + 1, n);

                // Backtrack
                board[row][col] = 0;
            }
        }
    }

    static void printBoard(int[][] board, int n) {

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (board[i][j] == 1) {
                    System.out.print("Q ");
                } else {
                    System.out.print(". ");
                }
            }

            System.out.println();
        }

        System.out.println();
    }

    public static void main(String[] args) {

        int n = 4;

        int[][] board = new int[n][n];

        long startTime = System.nanoTime();

        solve(board, 0, n);

        long endTime = System.nanoTime();

        System.out.println("Total Solutions: " + solutions);

        System.out.println("Execution Time: "
                + (endTime - startTime) + " ns");
    }
}