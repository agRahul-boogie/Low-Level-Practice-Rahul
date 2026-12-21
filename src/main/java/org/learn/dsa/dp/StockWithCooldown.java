package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * Return the maximum profit from buying and selling stock over the given days. You may hold
 * at most one share, and after selling you must wait one full day before buying again.
 * Assume 0 ≤ prices.length ≤ 5,000 and 0 ≤ prices[i] ≤ 1,000.
 *
 * <p><strong>Example</strong>
 * <pre>
 * [1, 2, 3, 0, 2]  →  3
 * </pre>
 * Buy at 1, sell at 2, wait through the day priced at 3, then buy at 0 and sell at 2. The
 * two profits are 1 and 2.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * [5, 4, 2]  →  0
 * </pre>
 * Trading is optional. With falling prices the best outcome comes from making no trades.
 */
public class StockWithCooldown {
    public static int maxProfit(int[] prices) {
        int [][]dp = new int[prices.length][2];
        for(int[] row: dp) Arrays.fill(row, -1);
        return maxProfit(prices, 0, 1, dp);
    }

    private static int maxProfit(int[] prices, int index, int canBuy, int[][]dp) {

        if(index>=prices.length) {
            return 0;
        }
        else if(dp[index][canBuy] != -1) {
            return dp[index][canBuy];
        }
        else {
            int profit;
            if(canBuy ==1) {
                // buy it
                int buyProfit =  maxProfit(prices, index+1, 0, dp) - prices[index];
                // not buy it
                int notBuyProfit =  maxProfit(prices, index+1, canBuy, dp);
                profit = Math.max(buyProfit, notBuyProfit);
            }
            else {
                // sell it
                int sellProfit = prices[index] + maxProfit(prices, index+2, 1, dp);
                // not sell it
                int skipSellProfit = maxProfit(prices, index+1, canBuy, dp);
                profit = Math.max(sellProfit, skipSellProfit);

            }
            return dp[index][canBuy] = profit;
        }
    }

    public static void main(String[] args) {
        check(new int[]{1,2,3,0,2}, 3);
        check(new int[]{2,1,4}, 3);
        check(new int[]{3,2,1}, 0);
        check(new int[]{1,2,0,2}, 2);
        check(new int[]{}, 0);
        System.out.println("All checks passed.");
    }

    private static void check(int[] prices, int expected) {
        int actual = maxProfit(prices);
        if (actual != expected) {
            String input = java.util.Arrays.deepToString(new Object[]{prices});
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
