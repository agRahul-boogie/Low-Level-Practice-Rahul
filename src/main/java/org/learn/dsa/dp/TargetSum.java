package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * Assign either + or - to every element. Count the assignments whose sum is target.
 * Assigning + or - to a zero counts as two distinct choices. Assume 1 ≤ nums.length ≤ 20,
 * nums[i] ≥ 0, and the array sum is at most 1,000. The target is between -1,000 and 1,000
 * inclusive.
 *
 * <p><strong>Example</strong>
 * <pre>
 * [1, 1, 1, 1, 1], target = 3  →  5
 * </pre>
 * Exactly one entry must receive a minus sign. Each of the five positions gives a distinct
 * assignment.
 *
 * <p><strong>Another case</strong>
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
