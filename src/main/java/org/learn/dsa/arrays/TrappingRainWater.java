package org.learn.dsa.arrays;

import java.util.Arrays;
import java.util.Objects;

/**
 * Trapping Rain Water
 *
 * Imagine a side view of solid bars of width one on a flat floor. height[i] is the height
 * of bar i. After rain, return the total units of water held between the bars.
 *
 * <p>Water runs off either outer edge. A unit of height above one bar holds one unit of
 * water if enclosed on both sides. Heights are nonnegative and total water fits in an int.
 *
 * <p><b>Worked example</b>
 * <pre>
 * height = [3, 0, 2, 0, 4]
 * Return  7
 * </pre>
 * The middle three bars hold 3, 1 and 3 units. The outer bars hold none. The water surface
 * cannot rise above the shorter outer wall.
 *
 * <p><b>Another case</b>
 * <pre>
 * height = [1, 2, 3]
 * Return  0
 * </pre>
 */
public class TrappingRainWater {
    public static int trap1(int[] height) {
        int length = height.length;
        if(length ==0) return 0;
        int total = 0;
        int[] maxLeft = new int[length];
        maxLeft[0] = height[0];
        int[] maxRight = new int[length];
        maxRight[length -1] = height[length -1];
        for(int i = 1; i< length -1; i++) {
            maxLeft[i] = Math.max(maxLeft[i-1], height[i-1]);
        }
        for(int i = length -2; i>=0; i--) {
            maxRight[i] = Math.max(maxRight[i+1], height[i+1]);
        }
        for(int i = 1; i< length -1; i++) {
            total = total + Math.max(Math.min(maxLeft[i], maxRight[i]) - height[i], 0);
        }

        return  total;
    }

    public static int trap2(int[] height) {
        int length = height.length;
        if(length ==0) return 0;
        int total = 0;
        int[] maxArray = new int[length];
        maxArray[0] = height[0];
        for(int i = 1; i< length -1; i++) {
            maxArray[i] = Math.max(maxArray[i-1], height[i-1]);
        }
        for(int i = length -2; i>=0; i--) {
            maxArray[i] = Math.min(maxArray[i],Math.max(maxArray[i+1], height[i+1]));
            total = total + Math.max(maxArray[i]- height[i], 0);
        }

        return  total;
    }

    public static int trap(int[] height) {
        int length = height.length;
        if(length ==0) return 0;
        int total = 0;
        int left =0;
        int right = length -1;
        int leftMax = height[0];
        int rightMax = height[length-1];
        // Each maximum tracks the tallest wall seen from that side.
        // The pointers bound the unprocessed bars, including the bar where they meet.
        while(left<=right) {
            // The smaller maximum limits the water level. A tall enough wall already
            // exists on the opposite side, so unseen bars cannot raise that limit.
            if(leftMax < rightMax) {
                // A bar taller than leftMax holds no water and becomes the new left wall.
                total = total + Math.max(leftMax-height[left], 0);
                leftMax = Math.max(height[left], leftMax);
                left ++;
            }
            else {
                // The same rule applies on the right. On a tie either side is safe.
                total = total + Math.max(rightMax - height[right], 0);
                rightMax = Math.max(height[right], rightMax);
                right --;
            }
        }

        return  total;
    }

    public static void main(String[] args) {
        check(new int[]{3, 0, 2, 0, 4}, 7);
        check(new int[]{1, 2, 3}, 0);
        check(new int[]{2, 0, 2}, 2);
        check(new int[]{}, 0);
        System.out.println("All checks passed.");
    }

    private static void check(int[] height, int expected) {
        var actual = trap(height);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
