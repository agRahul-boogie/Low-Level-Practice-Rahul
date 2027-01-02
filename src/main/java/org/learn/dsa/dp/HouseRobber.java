package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * Houses stand in a straight line. nums[i] is the money in house i. Return the largest
 * total you can collect without selecting neighboring houses.
 *
 * <p>Choosing house i rules out the houses immediately to its left and right. You may
 * skip any number of houses. Each house can contribute at most once.
 *
 * <p>There are 0 to 100 houses, each worth 0 to 1,000. An empty street yields 0.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [2, 7, 9, 3, 1]  →  12
 * </pre>
 * Houses at indices 0, 2 and 4 yield 2 + 9 + 1. The first and last houses are separate
 * ends of a street.
 *
 * <p><b>Another case</b>
 * <pre>
 * [4, 5, 4]  →  8
 * </pre>
 * Taking the middle house prevents taking either neighbor. The two outer houses together
 * are worth more.
 */
public class HouseRobber {
    public static int rob(int[] nums)  {
        int dp[] = new int[nums.length];
        Arrays.fill(dp, -1);
        return rob(nums, 0, dp);
//        throw new UnsupportedOperationException("Implement rob");
    }

    public static int rob(int[] nums, int i, int[]dp) {

        if(i>=nums.length) return 0;
        else if(i == nums.length-1) return nums[i];
        else if(dp[i]!=-1) return dp[i];
        else{
            return dp[i] = Math.max(rob(nums, i+1, dp), nums[i] + rob(nums, i+2, dp));
        }
    }

    public static void main(String[] args) {
        check(new int[]{2, 7, 9, 3, 1}, 12);
        check(new int[]{2, 1, 1, 2}, 4);
        check(new int[]{1, 2, 3, 1}, 4);
        check(new int[]{0, 0}, 0);
        check(new int[]{7}, 7);
        check(new int[]{}, 0);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int expected) {
        int actual = rob(nums);
        if (actual != expected) {
            throw new AssertionError(Arrays.toString(nums) + " expected " + expected + " but got " + actual);
        }
    }
}
