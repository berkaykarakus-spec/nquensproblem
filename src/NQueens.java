
import java.util.ArrayList;
import java.util.List;

public class NQueens {

    private int N;
    private int[][] board;

    private List<Step> steps = new ArrayList<>();

    public NQueens(int size) {
        N = size;
        board = new int[N][N];
    }

    private boolean isSafe(int row, int col) {

        // ust sutun
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 1) {
                return false;
            }
        }

        // Capraz
        for (int i = row - 1, j = col - 1;
             i >= 0 && j >= 0; i--, j--) {

            if (board[i][j] == 1) {
                return false;
            }
        }

        // Capraz
        for (int i = row - 1, j = col + 1;
             i >= 0 && j < N; i--, j++) {

            if (board[i][j] == 1) {
                return false;
            }
        }

        return true;
    }
    private void saveStep(String action, int row, int col,
                          String message) {

        int[][] snapshot = new int[N][N];

        for (int i = 0; i < N; i++) {
            snapshot[i] = board[i].clone();
        }

        steps.add(new Step(snapshot, action, row, col, message));
    }

    // Backtracking
    private boolean solve(int row) {

        // All queens have been placed
        if (row == N) {

            saveStep("SOLUTION", -1, -1,
                    "A complete solution has been found!");

            return true;
        }

        // Try every column in the current row
        for (int col = 0; col < N; col++) {

            saveStep("TRY", row, col,
                    "Trying position (" + row + ", " + col + ")");

            if (isSafe(row, col)) {

                board[row][col] = 1;

                saveStep("PLACE", row, col,
                        "Queen placed successfully.");

                if (solve(row + 1)) {
                    return true;
                }

                // Backtrack
                board[row][col] = 0;

                saveStep("BACKTRACK", row, col,
                        "Dead end! Removing the queen.");
            } else {

                saveStep("REJECT", row, col,
                        "This position is not safe.");
            }
        }

        return false;
    }
    public boolean solveNQueens() {

        steps.clear();

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                board[i][j] = 0;
            }
        }

        return solve(0);
    }

    public List<Step> getSteps() {
        return steps;
    }

    public int[][] getBoard() {
        return board;
    }

}

