package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * You start at ground level, step 0. Count how many different sequences of moves land
 * exactly on step n.
 *
 * <p>Each move climbs either one or two steps. You may reuse either move. Two sequences
 * differ if they choose different moves at any position. Landing above n does not count.
 *
 * <p>Return the number of sequences for 1 ≤ n ≤ 45.
 *
 * <p><b>Worked example</b>
 * <pre>
 * n = 3  →  3
 * </pre>
 * The sequences are [1, 1, 1], [1, 2] and [2, 1]. Taking the same moves in a different
 * order counts separately.
 *
 * <p><b>Another case</b>
 * <pre>
 * n = 1  →  1
 * </pre>
 * Only a single one-step move lands exactly on the destination. Overshooting is invalid.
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
