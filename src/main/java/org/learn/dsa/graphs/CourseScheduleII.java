package org.learn.dsa.graphs;

import java.util.*;

/**
 * Course Schedule II
 *
 * Return a sequence in which you can complete all courses numbered 0 through numCourses -
 * 1. A pair [a,b] means course b must be finished before a.
 *
 * <p>Every course must appear exactly once, including courses with no prerequisites. Any
 * valid order works. Return an empty array if no order satisfies all requirements. Course
 * IDs are valid.
 *
 * <p><b>Worked example</b>
 * <pre>
 * numCourses = 4
 * prerequisites = [[1, 0], [2, 0], [3, 1], [3, 2]]
 * Return  [0, 1, 2, 3]
 * </pre>
 * Course 0 must come first and course 3 must follow both 1 and 2. Either order for 1 and 2
 * is accepted.
 *
 * <p><b>Another case</b>
 * <pre>
 * numCourses = 2
 * prerequisites = [[0, 1], [1, 0]]
 * Return  []
 * </pre>
 */
public class CourseScheduleII {
    public static int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i=0; i<numCourses; i++) {
            adjList.add(new ArrayList<>());
        }
        int[] inDegree = new int[numCourses];
        for(int[] pre: prerequisites) {
            inDegree[pre[0]]++;
            adjList.get(pre[1]).add(pre[0]);
        }
        Queue<Integer> queue = new LinkedList<>();
        int[] ans = new int[numCourses];
        int j=0;
        for(int i=0; i<numCourses; i++) {
            if(inDegree[i] ==0) {
                ans[j] = i;
                j++;
                queue.add(i);
            }
        }
        while(!queue.isEmpty()) {
            int n = queue.poll();
            for(int i: adjList.get(n)) {
                inDegree[i]--;
                if(inDegree[i]==0) {
                    queue.add(i);
                    ans[j] = i;
                    j++;
                }
            }
        }
        return j==numCourses ? ans : new int[0];
    }

    public static void main(String[] args) {
        check(4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}}, new int[]{0, 1, 2, 3});
        check(2, new int[][]{{0, 1}, {1, 0}}, new int[]{});
        check(3, new int[][]{}, new int[]{0, 1, 2});
        System.out.println("All checks passed.");
    }

    private static void check(int numCourses, int[][] prerequisites, int[] expected) {
        var actual = findOrder(numCourses, prerequisites);

        if (actual.length != expected.length) throw new AssertionError("Wrong course count");
        if (actual.length == 0) return;
        int[] pos = new int[numCourses];
        Arrays.fill(pos, -1);
        for (int i = 0; i < actual.length; i++) {
            if (pos[actual[i]] != -1) throw new AssertionError("Repeated course");
            pos[actual[i]] = i;
        }
        for (int[] pair : prerequisites)
            if (pos[pair[1]] >= pos[pair[0]]) throw new AssertionError("Prerequisite violated");
    }
}
