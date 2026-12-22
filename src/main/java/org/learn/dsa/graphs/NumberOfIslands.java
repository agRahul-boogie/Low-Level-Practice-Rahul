package org.learn.dsa.graphs;

import java.util.LinkedList;
import java.util.Queue;

class Node{
    int x,  y;
    public Node(int i, int j) {
        x = i;
        y = j;
    }
}

/**
 * Each character in grid represents land ('1') or water ('0'). Return the number of
 * separate islands.
 *
 * <p>Two land cells belong to the same island if a chain of land cells connects them by
 * moving up, down, left or right. Touching at a corner alone does not connect them.
 * Count an island once regardless of its size.
 *
 * <p>The grid is nonempty and rectangular. A single land cell surrounded by water is one
 * island. You may modify the grid in place.
 *
 * <p><b>Worked example</b>
 * <pre>
 * 1 1 0 0
 * 0 1 0 1
 * 0 0 1 1
 * Island count = 2
 * </pre>
 * The three cells at the upper left form one island. The three at the lower right form
 * another. The two groups touch only diagonally.
 *
 * <p><b>Another case</b>
 * <pre>
 * 1 0
 * 0 1
 * Island count = 2
 * </pre>
 * Each isolated land cell counts as one island. A grid containing only water returns 0.
 */
public class NumberOfIslands {
    public static int numIslands(char[][] grid) {

        int[][] vis = new int[grid.length][grid[0].length];
        int count=0;
        for(int i=0; i<grid.length; i++) {
            for(int j=0; j<grid[0].length; j++) {
                if(grid[i][j]=='1' && vis[i][j] ==0) {
                    count++;
                    vis[i][j] = 1;
                    numIslands(grid, vis, i, j);
                }
            }
        }

return count;    }

    public static void numIslands(char[][] grid, int[][] vis, int i, int j) {
        int[] r = {1,-1,0,0};
        int[] c = {0,0, 1, -1};
        Queue<Node> queue = new LinkedList<>();
        queue.add(new Node(i, j));

        while(!queue.isEmpty()) {
            Node node = queue.poll();

            for(int x=0; x<4; x++) {
                    int row = node.x + r[x];
                    int col = node.y + c[x];
                    if(checkBound(row, col, grid.length, grid[0].length) && vis[row][col]==0 && grid[row][col]=='1') {
                        queue.add(new Node(row, col));
                        vis[row][col] = 1;
                    }

            }
        }
    }

    public static boolean checkBound(int i, int j, int r, int c) {
        if(i>=0 && i<r && j>=0 && j<c) return true;
        return false;
    }

    public static void main(String[] args) {
        check(3, "11000", "11000", "00100", "00011");
        check(2, "10", "01");
        check(1, "111", "101", "111");
        check(0, "000", "000");
        check(3, "10101");
        check(1, "1");
        System.out.println("All checks passed.");
    }

    private static void check(int expected, String... rows) {
        char[][] grid = new char[rows.length][];
        for (int row = 0; row < rows.length; row++) {
            grid[row] = rows[row].toCharArray();
        }
        int actual = numIslands(grid);
        if (actual != expected) {
            throw new AssertionError("Grid " + java.util.Arrays.toString(rows)
                    + " expected " + expected + " islands but got " + actual);
        }
    }
}
