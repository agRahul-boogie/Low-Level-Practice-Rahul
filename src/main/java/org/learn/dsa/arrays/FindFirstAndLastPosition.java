package org.learn.dsa.arrays;

import java.util.Arrays;

/**
 * Given an integer array sorted in nondecreasing order, return the inclusive
 * indices of the first and last occurrences of target. Return [-1, -1] when
 * target is absent. The array may be empty. Aim for O(log n) time.
 *
 * Example: nums = [5, 7, 7, 8, 8, 10], target = 8 returns [3, 4].
 */
public class FindFirstAndLastPosition {
    public static int[] searchRange(int[] nums, int target) {
        throw new UnsupportedOperationException("Implement searchRange");
    }

    public static void main(String[] args) {
        check(new int[]{5, 7, 7, 8, 8, 10}, 8, new int[]{3, 4});
        check(new int[]{5, 7, 7, 8, 8, 10}, 6, new int[]{-1, -1});
        check(new int[]{2, 2, 2}, 2, new int[]{0, 2});
        check(new int[]{1, Integer.MAX_VALUE, Integer.MAX_VALUE}, Integer.MAX_VALUE, new int[]{1, 2});
        check(new int[]{4}, 4, new int[]{0, 0});
        check(new int[]{}, 4, new int[]{-1, -1});
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int target, int[] expected) {
        int[] actual = searchRange(nums, target);
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(Arrays.toString(nums) + ", target=" + target
                    + " expected " + Arrays.toString(expected) + " but got " + Arrays.toString(actual));
        }
    }
}
