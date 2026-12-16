package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * Starting at step 0, climb exactly n stairs by taking one or two steps
 * at a time. Return the number of distinct sequences of moves.
 * Assume 1 <= n <= 45.
 *
 * Example: n = 3 returns 3. The moves can be [1, 1, 1], [1, 2], or [2, 1].
 */
public class ClimbingStairs {
    public static int climbStairs(int n) {
        int dp[] = new int[n+1];
        Arrays.fill(dp, -1);
        return climbStairs(n, dp, 0);
    }

    public static int climbStairs(int n, int[]dp, int i) {
        if(i>n){
            return 0;
        }
        else if(i==n) {
            return 1;
        }
        else if(dp[i]!=-1) {
            return dp[i];
        }
        else {
            return dp[i] = climbStairs(n, dp, i+1) + climbStairs(n, dp, i+2);
        }
    }

    public static void main(String[] args) {
        check(1, 1);
        check(2, 2);
        check(3, 3);
        check(5, 8);
        check(45, 1_836_311_903);
        System.out.println("All checks passed.");
    }

    private static void check(int n, int expected) {
        int actual = climbStairs(n);
        if (actual != expected) {
            throw new AssertionError("n=" + n + " expected " + expected + " but got " + actual);
        }
    }
}
