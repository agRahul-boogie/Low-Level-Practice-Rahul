package org.learn.dsa.graphs;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Each cell of grid contains an empty space (0), a fresh orange (1) or a rotten orange
 * (2). Return how many whole minutes pass before all oranges are rotten.
 *
 * <p>At the start of each minute, every rotten orange infects fresh neighbors directly
 * above, below, left and right. All changes happen together. Newly rotten oranges spread
 * infection starting the next minute. Empty cells stay empty.
 *
 * <p>Return 0 when no fresh orange exists initially. Return -1 if any fresh orange will
 * remain forever. The rectangular grid may be modified in place.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [[2, 1, 1],
 *  [1, 1, 0],
 *  [0, 1, 1]]  →  4
 * </pre>
 * The neighbors directly below and to the right of the initial rotten orange turn
 * together after one minute. The bottom-right orange turns last, at minute 4.
 *
 * <p><b>Another case</b>
 * <pre>
 * [[2, 1, 1],
 *  [0, 1, 1],
 *  [1, 0, 1]]  →  -1
 * </pre>
 * The bottom-left orange has no neighbor above, below, left or right that can infect it.
 * If there are no fresh oranges initially, return 0.
 */


public class RottingOranges {
    static class Node{
        int x,  y, time;
        public Node(int i, int j, int t) {
            x = i;
            y = j;
            time = t;
        }
    }
    public static int orangesRotting(int[][] grid) {

        int[] r = {1,-1,0,0};
        int[] c = {0,0,1,-1};
        Queue<Node> queue = new LinkedList<>();
        for(int i=0; i<grid.length; i++) {
            for(int j=0; j<grid[0].length; j++) {
                if(grid[i][j] ==2) {
                    queue.add(new Node(i, j,0));
                }
            }
        }
        int time = 0;
        while(!queue.isEmpty()) {
            Node node = queue.poll();
            time = node.time;
            for(int i=0; i<4; i++) {
                int row = node.x + r[i];
                int col = node.y + c[i];

                if(checkBound(row, col, grid.length, grid[0].length) && grid[row][col]==1) {
                    grid[row][col] = 2;
                    queue.add(new Node(row, col, node.time+1));
                }
            }
        }
        for(int i=0; i<grid.length; i++) {
            for(int j=0; j<grid[0].length; j++) {
                if(grid[i][j] ==1) {
                    return -1;
                }
            }
        }
        return time;
    }

    public static boolean checkBound(int i, int j, int r, int c) {
        if(i>=0 && i<r && j>=0 && j<c) return true;
        return false;
    }

    public static void main(String[] args) {
        check(new int[][]{{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}, 4);
        check(new int[][]{{2, 1, 1}, {0, 1, 1}, {1, 0, 1}}, -1);
        check(new int[][]{{2, 1, 1, 1, 2}}, 2);
        check(new int[][]{{0, 2}}, 0);
        check(new int[][]{{1}}, -1);
        System.out.println("All checks passed.");
    }

    private static void check(int[][] grid, int expected) {
        String input = Arrays.deepToString(grid);
        int actual = orangesRotting(grid);
        if (expected != actual) {
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
