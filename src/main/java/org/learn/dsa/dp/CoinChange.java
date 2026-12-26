package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * You have unlimited coins of each denomination in coins. Return the minimum number of
 * individual coins needed to pay exactly amount.
 *
 * <p>You can mix denominations and use the same one repeatedly. Paying more than the
 * requested amount is invalid. A payment of zero requires zero coins.
 *
 * <p>Return -1 if exact payment is impossible. There are 1 to 12 positive denominations
 * and amount is between 0 and 10,000.
 *
 * <p><b>Worked example</b>
 * <pre>
 * coins = [1, 2, 5], amount = 11  →  3
 * </pre>
 * Two 5s and one 1 reach 11. Even the two largest available coins total only 10.
 *
 * <p><b>Another case</b>
 * <pre>
 * coins = [2], amount = 3  →  -1
 * </pre>
 * Every possible total is even. For amount zero, the answer is 0 because no coins are
 * needed.
 */
public class CoinChange {
    public static int coinChange(int[] coins, int amount) {
        int dp[][] = new int[coins.length+1][amount+1];
        Arrays.stream(dp).forEach(d ->Arrays.fill(d, -1));
        int val= coinChange(coins, amount, 0, dp);
        return val == Integer.MAX_VALUE-2 ? -1 : val;
    }

    public static int coinChange(int[] coins, int amount,int index, int[][]dp) {
        if(index >= coins.length || amount<0) {
            return Integer.MAX_VALUE-2;
        }
        else if(amount == 0) {
            return 0;
        }
        else if(dp[index][amount] != -1) {
            return dp[index][amount];
        }
        else {
            return dp[index][amount]=Math.min(coinChange(coins, amount, index+1, dp),
                    1+coinChange(coins, amount-coins[index], index, dp));
        }

    }

    /*
     * Bottom-up tabulation alternative.
     * dp[a] is the fewest coins needed to make amount a.
     * It uses O(amount * coins.length) time and O(amount) space.
     * The recursive version above can exhaust the stack on large amounts.
     *
     * static int coinChangeTabulation(int[] coins, int amount) {
     *     int unreachable = amount + 1;
     *     int[] dp = new int[amount + 1];
     *     Arrays.fill(dp, unreachable);
     *     dp[0] = 0;
     *
     *     for (int a = 1; a <= amount; a++) {
     *         for (int coin : coins) {
     *             if (coin <= a) {
     *                 dp[a] = Math.min(dp[a], 1 + dp[a - coin]);
     *             }
     *         }
     *     }
     *
     *     return dp[amount] == unreachable ? -1 : dp[amount];
     * }
     */

    public static void main(String[] args) {
        check(new int[]{1, 2, 5}, 11, 3);
        check(new int[]{2}, 3, -1);
        check(new int[]{1, 3, 4}, 6, 2);
        check(new int[]{7, 3}, 3, 1);
        check(new int[]{5}, 0, 0);
        check(new int[]{Integer.MAX_VALUE, 2}, 4, 2);
        check(new int[]{2, 1}, 4, 2);
        check(new int[]{3, 2, 1}, 6, 2);
        check(new int[]{1}, 10_000, 10_000);
        System.out.println("All checks passed.");
    }

    private static void check(int[] coins, int amount, int expected) {
        int actual = coinChange(coins, amount);
        if (actual != expected) {
            throw new AssertionError(Arrays.toString(coins) + " with amount=" + amount
                    + " expected " + expected + " but got " + actual);
        }
    }
}
