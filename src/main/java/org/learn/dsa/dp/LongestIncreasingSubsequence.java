package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * Return the length of the longest strictly increasing subsequence. A subsequence may skip
 * elements but preserves their order. Assume 0 ≤ nums.length ≤ 2,500.
 *
 * <p><strong>Example</strong>
 * <pre>
 * [10, 9, 2, 5, 3, 7, 101, 18]  →  4
 * </pre>
 * Both [2, 3, 7, 18] and [2, 5, 7, 101] qualify. Return their length. The chosen indices
 * must increase.
 *
 * <p><strong>Another case</strong>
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
