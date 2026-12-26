package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * Count how many distinct combinations of the denominations in coins total exactly
 * amount. You have an unlimited supply of each coin.
 *
 * <p>A combination is determined by the number of coins of each denomination. For
 * example, 1 + 2 and 2 + 1 represent the same payment. Count all valid payments
 * regardless of how many coins they use.
 *
 * <p>An impossible amount has 0 combinations. Zero has 1 combination. There are 1 to 300
 * distinct positive denominations, amount ranges from 0 to 5,000 and the answer fits in
 * an int.
 *
 * <p><b>Worked example</b>
 * <pre>
 * coins = [1, 2, 5], amount = 5  →  4
 * </pre>
 * The combinations are [5], [2, 2, 1], [2, 1, 1, 1] and [1, 1, 1, 1, 1]. Reordering [2,
 * 2, 1] adds no new combination.
 *
 * <p><b>Another case</b>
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
