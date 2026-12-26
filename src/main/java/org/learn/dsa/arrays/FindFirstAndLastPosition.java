package org.learn.dsa.arrays;

import java.util.Arrays;

/**
 * Find the full range occupied by target in nums, an integer array sorted in
 * nondecreasing order. Repeated values are allowed.
 *
 * <p>Return [first, last] using zero-based inclusive indices. For example, a run
 * spanning indices 2 through 4 should give [2, 4], even if it contains three entries.
 *
 * <p>Return [-1, -1] if target is absent or nums is empty. Aim for O(log n) time.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [5, 7, 7, 8, 8, 10], target = 8  →  [3, 4]
 * </pre>
 * Both endpoints are zero-based and inclusive. Return the positions, even when the run
 * contains many copies.
 *
 * <p><b>Another case</b>
 * <pre>
 * [2, 5, 9], target = 5  →  [1, 1]
 * </pre>
 * A single occurrence has the same first and last index. Searching for 6 instead returns
 * [-1, -1].
 */
public class FindFirstAndLastPosition {
    public static int[] searchRange(int[] nums, int target) {
        int high = nums.length-1;
        int low = 0;
        int left = -1;
        int right = -1;
        while(low<=high) {
            int mid = low + (high - low) / 2;
            if(nums[mid]==target) {
                left = mid;
                high = mid-1;
            }
            else if(target < nums[mid]){
                high = mid-1;
            }
            else {
                low = mid+1;
            }

        }
         high = nums.length-1;
         low = 0;
        while(low<=high) {
            int mid = low + (high - low) / 2;
            if(nums[mid]==target) {
                right = mid;
                low = mid+1;
            }
            else if(target < nums[mid]){
                high = mid-1;
            }
            else {
                low = mid+1;
            }

        }
        return new int[]{left, right};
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
