package util;

public class Solution {
    public int totalNQueens(int n) {
        boolean[] cols = new boolean[n];
        boolean[] diagLeft = new boolean[2 * n - 1];   // row - col + (n - 1)
        boolean[] diagRight = new boolean[2 * n - 1];  // row + col
        return backtrack(0, n, cols, diagLeft, diagRight);
    }

    private int backtrack(int row, int n,
                          boolean[] cols,
                          boolean[] diagLeft,
                          boolean[] diagRight) {

        // Base case: placed queens in all rows
        if (row == n) {
            return 1;
        }

        int count = 0;

        // Try placing queen in each column of current row
        for (int col = 0; col < n; col++) {
            int dl = row - col + (n - 1); // left diagonal index
            int dr = row + col;           // right diagonal index

            // Check if column or diagonals are already occupied
            if (cols[col] || diagLeft[dl] || diagRight[dr]) {
                continue;
            }

            // Place queen
            cols[col] = diagLeft[dl] = diagRight[dr] = true;

            // Recurse to next row
            count += backtrack(row + 1, n, cols, diagLeft, diagRight);

            // Backtrack (remove queen)
            cols[col] = diagLeft[dl] = diagRight[dr] = false;
        }

        return count;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int n = 4; // Example: 4-Queens problem
        int result = solution.totalNQueens(n);
        System.out.println("Total solutions for " + n + "-Queens: " + result);
    }
}
