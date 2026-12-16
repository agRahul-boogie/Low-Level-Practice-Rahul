package org.learn.dsa.dp;

/**
 * Burst every balloon to maximize total coins. Bursting a balloon earns
 * its value times the values of its two remaining neighbors. A missing
 * neighbor has value 1. The remaining balloons close the gap.
 * Assume 0 <= nums.length <= 300 and 0 <= nums[i] <= 100.
 *
 * Example: [3,1,5,8] returns 167. Bursting 1, 5, 3, then 8 earns
 * 15, 120, 24, then 8 coins.
 */
public class BurstBalloons {
    public static int maxCoins(int[] nums) {
        throw new UnsupportedOperationException("Implement maxCoins");
    }

    public static void main(String[] args) {
        check(new int[]{3,1,5,8}, 167);
        check(new int[]{1,5}, 10);
        check(new int[]{7}, 7);
        check(new int[]{0,2}, 2);
        check(new int[]{2,2,2}, 14);
        check(new int[]{}, 0);
        System.out.println("All checks passed.");
    }

    private static void check(int[] nums, int expected) {
        int actual = maxCoins(nums);
        if (actual != expected) {
            String input = java.util.Arrays.deepToString(new Object[]{nums});
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
