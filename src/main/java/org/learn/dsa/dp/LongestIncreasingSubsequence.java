package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * Choose entries from nums at strictly increasing indices so their values also strictly
 * increase. Return the largest possible number of chosen entries.
 *
 * <p>You may skip entries between choices. You cannot reorder values or extend a
 * sequence by choosing an equal value. The sequence may start and end anywhere in the
 * array.
 *
 * <p>There are 0 to 2,500 integers. A nonempty decreasing array has answer 1. An empty
 * array has answer 0.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [10, 9, 2, 5, 3, 7, 101, 18]  →  4
 * </pre>
 * Both [2, 3, 7, 18] and [2, 5, 7, 101] qualify. Return their length. The chosen indices
 * must increase.
 *
 * <p><b>Another case</b>
 * <pre>
 * [4, 4, 4]  →  1
 * </pre>
 * Equal values cannot extend a strictly increasing sequence. An empty array returns 0.
 */
public class LongestIncreasingSubsequence {
    
    public static int lengthOfLIS(int[] nums) {
        int[][] dp = new int[nums.length][nums.length + 1];
        for (int[] d : dp) {
            Arrays.fill(d, -1);
        }
        return lengthOfLIS(nums, 0, -1, dp);
    }

    private static int lengthOfLIS(int[] nums, int index, int prevIndex, int[][] dp) {
        if (index == nums.length) {
            return 0;
        } else if (dp[index][prevIndex + 1] != -1) {
            return dp[index][prevIndex + 1];
        } else {
            int take =0;
            if(prevIndex == -1 || nums[index] > nums[prevIndex]) {
                take =1+  lengthOfLIS(nums, index+1, index, dp);
            }
            int notTake = lengthOfLIS(nums, index+1, prevIndex, dp);
            return dp[index][prevIndex+1] = Math.max(take, notTake);
        }
    }

    public static void main(String[] args) {
        check(new int[]{10, 9, 2, 5, 3, 7, 101, 18}, 4);
        check(new int[]{0, 1, 0, 3, 2, 3}, 4);
        check(new int[]{7, 7, 7}, 1);
        check(new int[]{5, 4, 3, 2, 1}, 1);
        check(new int[]{Integer.MIN_VALUE, 0, Integer.MAX_VALUE}, 3);
        check(new int[]{}, 0);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int expected) {
        int actual = lengthOfLIS(nums);
        if (actual != expected) {
            String input = java.util.Arrays.toString(nums);
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
