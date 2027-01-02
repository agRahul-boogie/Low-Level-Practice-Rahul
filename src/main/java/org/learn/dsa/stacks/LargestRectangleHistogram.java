package org.learn.dsa.stacks;

import java.util.Arrays;
import java.util.Objects;
import java.util.Stack;

/**
 * Largest Rectangle in Histogram
 *
 * Each entry is the nonnegative height of a unit-width bar standing on a common baseline.
 * Return the area of the largest rectangle that fits entirely under the histogram.
 *
 * <p>A rectangle spans one or more adjacent bars. Its height cannot exceed any covered
 * bar. Zero-height bars are allowed. The area fits in an int and an empty input gives 0.
 *
 * <p><b>Worked example</b>
 * <pre>
 * heights = [2, 1, 5, 6, 2, 3]
 * Return  10
 * </pre>
 * The neighboring bars 5 and 6 support a rectangle of height 5 and width 2. Extending left
 * or right forces a lower height.
 *
 * <p><b>Another case</b>
 * <pre>
 * heights = [2, 2, 2]
 * Return  6
 * </pre>
 */
public class LargestRectangleHistogram {
    public static int largestRectangleArea(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        int maxArray = 0;
        for(int i=0; i<heights.length; i++) {
            while(!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                int n = stack.pop();
                int psi = stack.isEmpty() ? -1: stack.peek();
                int nsi = i;
                maxArray = Math.max(maxArray, heights[n]*(nsi-psi-1));

            }
            stack.add(i);

        }
        while(!stack.isEmpty()) {
            int n = stack.pop();
            int psi = stack.isEmpty() ? -1: stack.peek();
            int nsi = heights.length;
            maxArray = Math.max(maxArray, heights[n]*(nsi-psi-1));
        }
        return maxArray;
    }

    public static void main(String[] args) {
        check(new int[]{2, 1, 5, 6, 2, 3}, 10);
        check(new int[]{2, 2, 2}, 6);
        check(new int[]{0}, 0);
        check(new int[]{}, 0);
        System.out.println("All checks passed.");
    }

    private static void check(int[] heights, int expected) {
        var actual = largestRectangleArea(heights);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
