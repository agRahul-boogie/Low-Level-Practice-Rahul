package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * prices[i] is the price of one share on day i. Start with no shares. Return the
 * greatest total profit from completed trades across all days.
 *
 * <p>You may buy one share, sell a share you hold, or wait. You may complete multiple
 * trades but hold at most one share at a time. Each trade earns its sale price minus its
 * purchase price.
 *
 * <p>After selling on day i, you must wait on day i + 1. The earliest next purchase is
 * day i + 2. Doing nothing earns zero.
 *
 * <p>There are 0 to 5,000 days with prices from 0 to 1,000. No transaction fees apply.
 *
 * <p><b>Worked example</b>
 * <pre>
 * [1, 2, 3, 0, 2]  →  3
 * </pre>
 * Buy at 1, sell at 2, wait through the day priced at 3, then buy at 0 and sell at 2.
 * The two profits are 1 and 2.
 *
 * <p><b>Another case</b>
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
