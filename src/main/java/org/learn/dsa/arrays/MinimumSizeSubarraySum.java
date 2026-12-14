package org.learn.dsa.arrays;

/**
 * Given a positive target and an array of positive integers, return the length of
 * the shortest contiguous subarray whose sum is at least target. Return 0 if no
 * such subarray exists. The input array can be empty.
 *
 * Example: target = 7, nums = [2, 3, 1, 2, 4, 3] returns 2 because [4, 3]
 * is the shortest qualifying subarray.
 */
public class MinimumSizeSubarraySum {
    public static int minSubArrayLen(int target, int[] nums) {
        long sum = 0;
        int ans = Integer.MAX_VALUE;
        int j=0;
        for(int i=0; i<nums.length; i++) {
            sum = sum + nums[i];
            while(sum >= target) {
                ans = Math.min(ans, i-j+1);
                sum = sum - nums[j];
                j++;
            }
        }
        return ans == Integer.MAX_VALUE ? 0 : ans;
    }

    public static void main(String[] args) {
        check(7, new int[]{2, 3, 1, 2, 4, 3}, 2);
        check(4, new int[]{1, 4, 4}, 1);
        check(7, new int[]{8}, 1);
        check(11, new int[]{1, 2, 3, 4, 5}, 3);
        check(10, new int[]{1, 2, 3}, 0);
        check(1, new int[]{}, 0);
        check(Integer.MAX_VALUE, new int[]{Integer.MAX_VALUE - 1, 2}, 2);
        System.out.println("All checks passed.");
    }

    private static void check(int target, int[] nums, int expected) {
        int actual = minSubArrayLen(target, nums);
        if (actual != expected) {
            throw new AssertionError("Target " + target + ", array "
                    + java.util.Arrays.toString(nums) + " expected " + expected
                    + " but got " + actual);
        }
    }
}
