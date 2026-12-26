package org.learn.dsa.graphs;

import java.util.*;

/**
 * Pacific Atlantic Water Flow
 *
 * The Pacific touches the top and left edges of an island. The Atlantic touches the bottom
 * and right edges. Return all zero-based [row, column] cells from which rain can reach
 * both oceans.
 *
 * <p>Water can move up, down, left or right to an equal or lower height and flow off a
 * touching edge. The two routes may differ. The grid is nonempty and rectangular. Return
 * each cell once in any order.
 *
 * <p><b>Worked example</b>
 * <pre>
 * heights = [[1, 2],
 *           [3, 4]]
 * Return  [[0, 1], [1, 0], [1, 1]]
 * </pre>
 * The upper-right and lower-left cells touch both oceans. The bottom-right cell can flow
 * down to either of those cells. The top-left cell cannot escape to the Atlantic.
 *
 * <p><b>Another case</b>
 * <pre>
 * heights = [[5]]
 * Return  [[0, 0]]
 * </pre>
 */
public class PacificAtlanticWaterFlow {
    public record Node (int x, int y){}

    private static void bfs(Queue<Node> cells, int[][] heights, int[][] reachable) {
        int rows = heights.length;
        int cols = heights[0].length;

        int[] deltaRow = {-1, 1, 0, 0};
        int[] deltaCol = {0, 0, -1, 1};

        // Process all cells in multi-source BFS order.
        while (!cells.isEmpty()) {
            Node cell = cells.poll();

            int row = cell.x;
            int col = cell.y;

            // Explore all four orthogonal neighbors.
            for (int direction = 0; direction < 4; direction++) {
                int nextRow = row + deltaRow[direction];
                int nextCol = col + deltaCol[direction];

                // Check if the next cell is inside the grid.
                if (nextRow >= 0 && nextCol >= 0 && nextRow < rows && nextCol < cols) {
                    // Move in reverse flow direction toward higher cells.
                    if (reachable[nextRow][nextCol] == 0 && heights[nextRow][nextCol] >= heights[row][col]) {
                        reachable[nextRow][nextCol] = 1;
                        cells.offer(new Node(nextRow, nextCol));
                    }
                }
            }
        }
    }
    public static List<List<Integer>> pacificAtlantic(int[][] heights) {
        if(heights.length ==0) return new ArrayList<>();
        int rowsTotal = heights.length;
        int columnTotal = heights[0].length;
        int[][] pacific = new int[rowsTotal][columnTotal];
        int[][] atlantic = new int[rowsTotal][columnTotal];

        Queue<Node> pacificQueue = new LinkedList<>();
        Queue<Node> atlanticQueue= new LinkedList<>();
        for(int i=0; i<rowsTotal; i++) {
            if(pacific[i][0] !=1) {
                pacificQueue.add( new Node(i, 0));
                pacific[i][0] =1;
            }
            if(atlantic[i][columnTotal-1] != 1){
                atlanticQueue.add(new Node(i, columnTotal-1));
                atlantic[i][columnTotal-1] = 1;
            }

        }

        for(int i=0; i<columnTotal; i++) {
            if (pacific[0][i] != 1) {
                pacificQueue.add(new Node(0, i));
                pacific[0][i] = 1;
            }
            if (atlantic[rowsTotal-1][i] != 1) {
                atlanticQueue.add(new Node(rowsTotal-1, i));
                atlantic[rowsTotal-1][i] = 1;
            }
        }

        bfs(pacificQueue, heights, pacific);

        // Mark reverse-reachable Atlantic cells.
        bfs(atlanticQueue, heights, atlantic);

        List<List<Integer>> answer = new ArrayList<>();

        // Collect cells reachable from both oceans.
        for (int row = 0; row < rowsTotal; row++) {
            for (int col = 0; col < columnTotal; col++) {
                if (pacific[row][col] == 1 && atlantic[row][col] == 1) {
                    answer.add(Arrays.asList(row, col));
                }
            }
        }
        return answer;
    }

    public static void main(String[] args) {
        check(new int[][]{{1, 2}, {3, 4}}, List.of(List.of(0, 1), List.of(1, 0), List.of(1, 1)));
        check(new int[][]{{5}}, List.of(List.of(0, 0)));
        check(new int[][]{{2, 2}}, List.of(List.of(0, 0), List.of(0, 1)));
        System.out.println("All checks passed.");
    }

    private static Set<List<Integer>> normalized(List<List<Integer>> rows) {
        var result = new HashSet<List<Integer>>();
        for (var row : rows) {
            var copy = new ArrayList<>(row);
            result.add(copy);
        }
        return result;
    }

    private static void check(int[][] heights, List<List<Integer>> expected) {
        var actual = pacificAtlantic(heights);
        if (!(actual.size() == expected.size() && normalized(actual).equals(normalized(expected)))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
