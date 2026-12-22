package org.learn.dsa.dp;

/**
 * You have a row of balloons. Each entry in nums is the number printed on one balloon.
 * Choose the order in which to burst them all. Return the largest total number of coins
 * you can earn.
 *
 * <p>On each turn, choose any balloon still present. Multiply its value by the values of
 * its immediate left and right neighbors in the current row. Add this product to your
 * total.
 *
 * <p>A missing neighbor contributes 1. After a burst, remove that balloon and close the
 * gap. The neighbors for the next turn can therefore change. A zero is a real balloon
 * and stays in the row until you burst it.
 *
 * <p>The input contains 0 to 300 balloons with values from 0 to 100. An empty row earns
 * 0 coins.
 *
 * <p><b>Worked example</b>
 * <pre>
 * Input  nums = [3, 1, 5, 8]
 *
 * Before burst   Burst   Coins earned        Remaining
 * [3, 1, 5, 8]     1     3 × 1 × 5 =  15     [3, 5, 8]
 * [3, 5, 8]        5     3 × 5 × 8 = 120     [3, 8]
 * [3, 8]           3     1 × 3 × 8 =  24     [8]
 * [8]              8     1 × 8 × 1 =   8     []
 *
 * Return 167
 * </pre>
 * The key change happens on the second turn. Bursting 1 made 3 and 5 neighbors. The four
 * rewards total 15 + 120 + 24 + 8 = 167.
 *
 * <p><b>Another case</b>
 * <pre>
 * nums = [1, 5]
 * Burst 1 first    1 × 1 × 5 + 1 × 5 × 1 = 10
 * Burst 5 first    1 × 5 × 1 + 1 × 1 × 1 =  6
 * Return 10
 * </pre>
 * Both orders start with a reward of 5. The final reward depends on which balloon
 * remains. A single balloon worth 7 earns 1 × 7 × 1 = 7.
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
