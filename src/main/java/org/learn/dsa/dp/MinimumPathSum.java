package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * Each cell of grid has a cost. Start in the upper-left cell and reach the lower-right
 * cell with the smallest possible total cost. Return that sum.
 *
 * <p>Each move goes exactly one cell right or one cell down. No diagonal moves or jumps
 * are allowed. Pay for every cell on the route, including both endpoints.
 *
 * <p>The grid is nonempty and rectangular with at most 200 rows and 200 columns. Each
 * cost is between 0 and 200.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [[1, 3, 1],
 *  [1, 5, 1],
 *  [4, 2, 1]]  →  7
 * </pre>
 * Moving right twice and down twice visits 1, 3, 1, 1 and 1. Return their sum, including
 * the starting cell.
 *
 * <p><b>Another case</b>
 * <pre>
 * [[6]]  →  6
 * </pre>
 * The only cell is both the start and destination. Count its cost once.
 */
public class MinimumPathSum {
    public static int minPathSum(int[][] grid) {
        int[][] dp = new int[grid.length][grid[0].length];
        for(int[] row: dp) {
            Arrays.fill(row, -1);
        }
        return minPathSum(grid, 0, 0, dp);
    }

    public static int minPathSum(int[][] grid, int i, int j, int[][]dp) {
        if(i== grid.length || j== grid[0].length) {
            return Integer.MAX_VALUE;
        }
        else if(i== grid.length-1 && j == grid[0].length-1) {
            return dp[i][j] = grid[i][j];
        }
        else if(dp[i][j] != -1) {
            return dp[i][j];
        }
        else {
            return dp[i][j] = grid[i][j] + Math.min(minPathSum(grid, i+1, j, dp), minPathSum(grid, i, j+1, dp));
        }
    }

    public static void main(String[] args) {
        check(new int[][]{{1,3,1},{1,5,1},{4,2,1}}, 7);
        check(new int[][]{{1,2},{1,1}}, 3);
        check(new int[][]{{0}}, 0);
        check(new int[][]{{1,2,3}}, 6);
        check(new int[][]{{1},{2},{3}}, 6);
        System.out.println("All checks passed.");
    }

    private static void check(int[][] grid, int expected) {
        int actual = minPathSum(grid);
        if (actual != expected) {
            String input = java.util.Arrays.deepToString(new Object[]{grid});
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
