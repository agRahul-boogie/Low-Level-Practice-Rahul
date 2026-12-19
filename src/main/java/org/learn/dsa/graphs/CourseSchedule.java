package org.learn.dsa.graphs;

import java.util.*;

/**
 * Decide whether all courses numbered 0 through numCourses - 1 can be finished. Each
 * prerequisite [course, requiredCourse] means requiredCourse must be completed before
 * course. Course IDs are valid and prerequisite pairs are distinct. A course may depend on
 * itself.
 *
 * <p><strong>Example</strong>
 * <pre>
 * numCourses = 4, prerequisites = [[1, 0], [2, 0], [3, 1], [3, 2]]  →  true
 * </pre>
 * Course 0 unlocks both 1 and 2. Course 3 requires both. One valid order is [0, 1, 2, 3].
 * Only the yes-or-no result is required.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * numCourses = 2, prerequisites = [[1, 0], [0, 1]]  →  false
 * </pre>
 * Each course requires the other first. Neither can start. A course that requires itself
 * also makes completion impossible.
 */


public class CourseSchedule {
    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adList = new ArrayList<>();
        for(int i=0; i<numCourses; i++) {
            adList.add(new ArrayList<>());
        }
        for(int i=0; i<prerequisites.length; i++) {
            adList.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }

        Queue<Integer> queue = new LinkedList<>();
        int[] inDegree = new int[numCourses];

        for(List<Integer> list: adList) {
            for(int i: list) inDegree[i]++;
        }
        for(int i=0; i<numCourses; i++) if(inDegree[i]==0) queue.add(i);

        int count = 0;
        while(!queue.isEmpty()) {
            int node = queue.poll();
            count++;
            for(int i: adList.get(node)) {
                inDegree[i]--;
                if(inDegree[i]==0) queue.add(i);
            }
        }

        return count == numCourses;
    }

    public static void main(String[] args) {
        check(2, new int[][]{{1, 0}}, true);
        check(2, new int[][]{{1, 0}, {0, 1}}, false);
        check(4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}}, true);
        check(5, new int[][]{{1, 0}, {3, 2}, {4, 3}, {2, 4}}, false);
        check(1, new int[][]{{0, 0}}, false);
        check(3, new int[][]{}, true);
        System.out.println("All checks passed.");
    }

    private static void check(int numCourses, int[][] prerequisites, boolean expected) {
        boolean actual = canFinish(numCourses, prerequisites);
        if (actual != expected) {
            throw new AssertionError(numCourses + " courses with " + Arrays.deepToString(prerequisites)
                    + " expected " + expected + " but got " + actual);
        }
    }
}
