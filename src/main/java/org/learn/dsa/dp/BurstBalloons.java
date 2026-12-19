package org.learn.dsa.dp;

/**
 * Burst every balloon to maximize total coins. Bursting a balloon earns its value times the
 * values of its two remaining neighbors. A missing neighbor has value 1. The remaining
 * balloons close the gap. Assume 0 ≤ nums.length ≤ 300 and 0 ≤ nums[i] ≤ 100.
 *
 * <p><strong>Example</strong>
 * <pre>
 * [3, 1, 5, 8]  →  167
 * </pre>
 * Burst values 1, 5, 3 and 8 in that order. The rewards are 15, 120, 24 and 8. After 1
 * disappears, 3 and 5 become neighbors, so bursting 5 earns 3 × 5 × 8.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * [7]  →  7
 * </pre>
 * Both neighbors are missing, so the reward is 1 × 7 × 1. With no balloons the total is
 * zero.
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
