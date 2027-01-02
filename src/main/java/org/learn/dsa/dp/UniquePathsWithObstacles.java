package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * Count the distinct routes through grid from the upper-left cell to the lower-right
 * cell. Each cell is either open (0) or blocked (1).
 *
 * <p>A move goes one cell right or down. You may visit only open cells. You cannot jump
 * over a blocked cell. A blocked start or destination means zero routes.
 *
 * <p>A single open cell counts as one route. The grid is nonempty and rectangular with
 * at most 100 rows and 100 columns. The answer fits in an int.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [[0, 0, 0],
 *  [0, 1, 0],
 *  [0, 0, 0]]  →  2
 * </pre>
 * The blocked center leaves two routes. Go right twice then down twice, or down twice
 * then right twice.
 *
 * <p><b>Another case</b>
 * <pre>
 * [[0, 1, 0]]  →  0
 * </pre>
 * Both endpoints are open, but the only route crosses a blocked cell. You cannot jump
 * over it.
 */
public class UniquePathsWithObstacles {
    public static int uniquePathsWithObstacles(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int dp[][] = new int[rows][cols];
        Arrays.stream(dp).forEach(d ->Arrays.fill(d, -1));
        return uniquePathsWithObstacles(grid,rows, cols, 0, 0, dp);
    }

    public static int uniquePathsWithObstacles(int[][]grid, int rows, int cols, int i, int j, int[][]dp) {
        if(i>=rows || j>= cols || grid[i][j] ==1) {
            return 0;
        }
        else if(i==rows-1 && j==cols-1 && grid[i][j]==0){
            return 1;
        }
        else if(dp[i][j] != -1) {
            return dp[i][j];
        }
        else {
            return dp[i][j] = uniquePathsWithObstacles(grid,rows, cols, i+1,j, dp) + uniquePathsWithObstacles(grid,rows, cols, i, j+1, dp);
        }
    }

    public static void main(String[] args) {
        check(new int[][]{{0,0,0}, {0,1,0}, {0,0,0}}, 2);
        check(new int[][]{{0,0}, {0,0}}, 2);
        check(new int[][]{{1}}, 0);
        check(new int[][]{{0}}, 1);
        check(new int[][]{{0,0}, {0,1}}, 0);
        check(new int[][]{{0,1,0}}, 0);
        check(new int[][]{{0}, {0}, {0}}, 1);
        System.out.println("All checks passed.");
    }

    private static void check(int[][] grid, int expected) {
        int actual = uniquePathsWithObstacles(grid);
        if (actual != expected) {
            String input = java.util.Arrays.deepToString(grid);
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
