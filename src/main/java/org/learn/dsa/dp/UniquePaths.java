package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * Count the paths from the top-left cell to the bottom-right cell of a rows-by-cols grid.
 * Each move goes one cell right or one cell down. Assume 1 ≤ rows, cols ≤ 100 and the answer
 * fits in an int.
 *
 * <p><strong>Example</strong>
 * <pre>
 * rows = 3, cols = 7  →  28
 * </pre>
 * Every route uses two down moves and six right moves. Choosing the two positions for the
 * down moves among eight gives 28 routes.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * rows = 1, cols = 1  →  1
 * </pre>
 * The start already equals the destination. Staying there counts as one path.
 */
public class UniquePaths {
    public static int uniquePaths(int rows, int cols) {
        int dp[][] = new int[rows][cols];
        Arrays.stream(dp).forEach(d ->Arrays.fill(d, -1));
        return uniquePaths(rows, cols, 0, 0, dp);
    }

    public static int uniquePaths(int rows, int cols, int i, int j, int[][]dp) {
        if(i>=rows || j>= cols) {
            return 0;
        }
        else if(i==rows-1 && j==cols-1){
            return 1;
        }
        else if(dp[i][j] != -1) {
            return dp[i][j];
        }
        else {
            return dp[i][j] = uniquePaths(rows, cols, i+1,j, dp) + uniquePaths(rows, cols, i, j+1, dp);
        }
    }


        public static void main(String[] args) {
        check(3, 7, 28);
        check(7, 3, 28);
        check(2, 2, 2);
        check(1, 1, 1);
        check(1, 100, 1);
        check(100, 1, 1);
        System.out.println("All checks passed.");
    }

    private static void check(int rows, int cols, int expected) {
        int actual = uniquePaths(rows, cols);
        if (actual != expected) {
            throw new AssertionError(rows + "x" + cols + " expected " + expected + " but got " + actual);
        }
    }
}
