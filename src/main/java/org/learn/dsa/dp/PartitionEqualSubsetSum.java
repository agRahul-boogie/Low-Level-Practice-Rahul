package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * Decide whether nums can be split into two groups with equal sums. Assign each array entry
 * to exactly one group. Duplicate values are separate entries. Assume 1 ≤ nums.length ≤ 200
 * and 1 ≤ nums[i] ≤ 100.
 *
 * <p><strong>Example</strong>
 * <pre>
 * [1, 5, 11, 5]  →  true
 * </pre>
 * The groups [11] and [1, 5, 5] each total 11. Group sizes may differ and entries need not
 * be adjacent.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * [1, 2, 5]  →  false
 * </pre>
 * The total is 8, but no group sums to 4. You cannot reuse the single 2.
 */
public class PartitionEqualSubsetSum {
    public static boolean canPartition(int[] nums) {
        int sum = Arrays.stream(nums).sum();
        if(sum%2 !=0) return false;
        int[][]dp = new int[nums.length][sum/2+1];
        Arrays.stream(dp).forEach(d ->Arrays.fill(d, -1));

        return canPartition(nums, 0, sum/2, dp);
    }

    public static boolean canPartition(int[] nums, int index, int target, int[][]dp) {
        if(index>nums.length-1) {
            return false;
        }
        else if(nums[index] == target) {
            return true;
        }
        else if(dp[index][target]!= -1) {
            return dp[index][target]==1;
        }
        else {
            boolean result = false;
            if(target>nums[index]) {
                result = canPartition(nums, index+1, target-nums[index],dp);
            }
            result = result || canPartition(nums, index+1, target, dp);
            dp[index][target] = (result ? 1: 0);
            return result;
        }
    }

    public static void main(String[] args) {
        check(new int[]{1, 5, 11, 5}, true);
        check(new int[]{1, 2, 3, 5}, false);
        check(new int[]{1, 2, 5}, false);
        check(new int[]{2, 2}, true);
        check(new int[]{4, 3, 2, 3}, true);
        check(new int[]{2}, false);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, boolean expected) {
        boolean actual = canPartition(nums);
        if (actual != expected) {
            throw new AssertionError(java.util.Arrays.toString(nums) + " expected " + expected + " but got " + actual);
        }
    }
}
