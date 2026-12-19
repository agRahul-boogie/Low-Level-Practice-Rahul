package org.learn.dsa.arrays;

import java.util.Arrays;

/**
 * Given an array of distinct integers sorted in ascending order, return the index of target
 * or -1 if it is absent. The array may be empty. Aim for O(log n) time and O(1) auxiliary
 * space.
 *
 * <p><strong>Example</strong>
 * <pre>
 * [-4, 0, 3, 9], target = 3  →  2
 * </pre>
 * Indices start at zero. The value 3 occupies the third position.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * [-4, 0, 3, 9], target = 2  →  -1
 * </pre>
 * A gap between values has no matching index. An empty array also returns -1.
 */
public class BinarySearch {
    public static int search(int[] nums, int target) {

        int low =0;
        int high = nums.length-1;
        while(low<=high) {
            int mid = low + (high - low) / 2;
            if(nums[mid]==target) {
                return mid;
            }
            else if(target< nums[mid]) {
                high = mid-1;
            }
            else low = mid+1;
        }
        return -1;
    }

    public static void main(String[] args) {
        check(new int[]{-5, -2, 0, 4, 9}, 0, 2);
        check(new int[]{-5, -2, 0, 4, 9}, -5, 0);
        check(new int[]{-5, -2, 0, 4, 9}, 9, 4);
        check(new int[]{-5, -2, 0, 4, 9}, 3, -1);
        check(new int[]{2, 7}, 7, 1);
        check(new int[]{6}, 6, 0);
        check(new int[]{6}, 4, -1);
        check(new int[]{}, 6, -1);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int target, int expected) {
        int actual = search(nums, target);
        if (actual != expected) {
            throw new AssertionError("Target " + target + " in " + Arrays.toString(nums)
                    + " expected index " + expected + " but got " + actual);
        }
    }
}
