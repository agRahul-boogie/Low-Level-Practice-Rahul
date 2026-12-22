package org.learn.dsa.arrays;

import java.util.Arrays;
import java.util.Objects;

/**
 * Container With Most Water
 *
 * Vertical lines stand at integer positions along a flat floor. Choose two lines as walls
 * and return the largest volume they can enclose at unit depth.
 *
 * <p>The distance between positions is their index difference. Water spills over the
 * shorter wall. Ignore lines between the chosen pair. There are at least two nonnegative
 * heights and the result fits in an int.
 *
 * <p><b>Worked example</b>
 * <pre>
 * height = [1, 8, 6, 2, 5, 4, 8, 3, 7]
 * Return  49
 * </pre>
 * Lines at indices 1 and 8 are seven units apart. Their heights are 8 and 7, so the area
 * is 7 × 7 = 49.
 *
 * <p><b>Another case</b>
 * <pre>
 * height = [1, 1]
 * Return  1
 * </pre>
 */
public class ContainerWithMostWater {
    public static int maxArea(int[] height) {
        int i=0, j = height.length-1;
        int max = 0;
        while(i<j) {
            max = Math.max(max, (j-i)*Math.min(height[i],height[j]));
            if(height[i] > height[j]) j--;
            else i++;
        }
        return max;
    }

    public static void main(String[] args) {
        check(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}, 49);
        check(new int[]{1, 1}, 1);
        check(new int[]{0, 4, 0}, 0);
        System.out.println("All checks passed.");
    }

    private static void check(int[] height, int expected) {
        var actual = maxArea(height);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
