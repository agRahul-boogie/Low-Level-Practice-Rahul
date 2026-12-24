package org.learn.dsa.arrays;

import java.util.Arrays;
import java.util.Objects;

/**
 * Find Minimum in Rotated Sorted Array
 *
 * Return the smallest value in a nonempty array of distinct integers originally sorted in
 * increasing order and then rotated.
 *
 * <p>A rotation takes a prefix and moves it to the end in the same order. An unrotated
 * array is valid. Aim for O(log n) time.
 *
 * <p><b>Worked example</b>
 * <pre>
 * nums = [3, 4, 5, 1, 2]
 * Return  1
 * </pre>
 * Moving [1,2] to the end of [1,2,3,4,5] gives the first input. The smallest value is 1
 * even though it is at index 3.
 *
 * <p><b>Another case</b>
 * <pre>
 * nums = [-4, 0, 3]
 * Return  -4
 * </pre>
 */
public class FindMinimumRotatedArray {
    public static int findMin(int[] nums) {

        int low = 0;
        int high = nums.length-1;
        int min = Integer.MAX_VALUE;
        while(low<=high) {
            int mid = low + (high-low)/2;
            if(nums[low] <= nums[mid]) {
                min = Math.min(min, nums[low]);
                low = mid+1;
            }
            else {
                min = Math.min(min, nums[mid]);
                high = mid-1;

            }
        }
        return min;
    }

    public static void main(String[] args) {
        check(new int[]{3, 4, 5, 1, 2}, 1);
        check(new int[]{-4, 0, 3}, -4);
        check(new int[]{7}, 7);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int expected) {
        var actual = findMin(nums);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
