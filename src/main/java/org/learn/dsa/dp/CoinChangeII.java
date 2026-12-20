package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * Count the combinations of coins that add up to amount. Denominations are distinct positive
 * integers and can be reused. Different orders of the same coins count as one combination.
 * Assume 0 ≤ amount ≤ 5,000, there are 1 to 300 denominations, and the result fits in an
 * int.
 *
 * <p><strong>Example</strong>
 * <pre>
 * coins = [1, 2, 5], amount = 5  →  4
 * </pre>
 * The combinations are [5], [2, 2, 1], [2, 1, 1, 1] and [1, 1, 1, 1, 1]. Reordering [2, 2,
 * 1] adds no new combination.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * coins = [2], amount = 0  →  1
 * </pre>
 * Choosing no coins is one valid combination. For amount 3 there are zero combinations.
 */
public class CoinChangeII {
    public static int change(int amount, int[] coins) {
        int[][]dp = new int[coins.length][amount+1];
        for(int[] row: dp) {
            Arrays.fill(row, -1);
        }
        return coinChange(coins, 0, amount, dp);    }

    public static int coinChange(int[] coins, int index, int amount,int[][]dp) {
        int ans = 0;
        if(index == coins.length-1) {
           ans = amount%coins[index] ==0 ?1: 0;
        }
        else if(dp[index][amount] != -1 ) {
            ans = dp[index][amount];
        }
        else {
            int notTake = coinChange(coins, index+1, amount, dp);
            int take = 0;
            if(amount >= coins[index]) {
                take = coinChange(coins, index, amount-coins[index], dp);
            }
            ans = take + notTake;
        }
        return dp[index][amount] = ans;
    }

    public static void main(String[] args) {
        check(5, new int[]{1,2,5}, 4);
        check(3, new int[]{2}, 0);
        check(0, new int[]{2,5}, 1);
        check(4, new int[]{1,2}, 3);
        check(10, new int[]{10}, 1);
        System.out.println("All checks passed.");
    }



    private static void check(int amount, int[] coins, int expected) {
        int actual = change(amount, coins);
        if (actual != expected) {
            String input = java.util.Arrays.deepToString(new Object[]{amount, coins});
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
