package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * Place either a plus sign or a minus sign before every entry of nums. Return the number
 * of sign assignments whose resulting sum equals target.
 *
 * <p>Every position is used exactly once. Two assignments differ if the sign at any
 * position differs, even when the entry is zero. Identical values at different positions
 * are separate choices.
 *
 * <p>There are 1 to 20 nonnegative entries whose total is at most 1,000. The target
 * ranges from -1,000 to 1,000. Return 0 if no assignment works.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [1, 1, 1, 1, 1], target = 3  →  5
 * </pre>
 * Exactly one entry must receive a minus sign. Each of the five positions gives a
 * distinct assignment.
 *
 * <p><b>Another case</b>
 * <pre>
 * [0, 1], target = 1  →  2
 * </pre>
 * Both +0 + 1 and -0 + 1 qualify. Every position receives a sign, including zeros.
 */
public class TargetSum {
    public static int findTargetSumWays(int[] nums, int target) {

        int sum = Arrays.stream(nums).sum();
        if(target > sum) return 0;
        if((sum-target)%2!=0) return 0;
        int ourTarget = (sum-target)/2;
        int[][]dp = new int[nums.length][ourTarget+1];
        for(int[] row: dp) {
            Arrays.fill(row, -1);
        }
        return findTargetSumWays(nums, 0, ourTarget, dp);
    }


    public static int findTargetSumWays(int[] nums,  int index, int target, int[][]dp) {
        int ans = 0;
        if(index == nums.length-1) {
            if(target ==0 && nums[index]==0) {
                ans =2;
            }
            else{
                ans = target == nums[index] || target == 0? 1: 0;
            }
        }
        else if(dp[index][target] != -1 ) {
            ans = dp[index][target];
        }
        else {
            int notTake = findTargetSumWays(nums, index+1, target, dp);
            int take = 0;
            if(target >= nums[index]) {
                take = findTargetSumWays(nums, index+1, target-nums[index], dp);
            }
            ans = take + notTake;
        }
        return dp[index][target] = ans;

    }
    public static void main(String[] args) {
        check(new int[]{1,1,1,1,1}, 3, 5);
        check(new int[]{1}, -1, 1);
        check(new int[]{1,2}, 0, 0);
        check(new int[]{0,0,1}, 1, 4);
        check(new int[]{0}, 0, 2);
        check(new int[]{2}, 3, 0);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int target, int expected) {
        int actual = findTargetSumWays(nums, target);
        if (actual != expected) {
            String input = java.util.Arrays.deepToString(new Object[]{nums, target});
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
