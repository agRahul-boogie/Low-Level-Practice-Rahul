package org.learn.dsa.dp;

/**
 * Decode digits using 1 = A through 26 = Z. Return the number of ways to
 * decode the entire string. A code cannot start with zero. The input contains
 * 1 to 45 digits.
 *
 * Example: "226" returns 3 for [2,2,6], [22,6], and [2,26].
 */
public class DecodeWays {
    public static int numDecodings(String digits) {
        throw new UnsupportedOperationException("Implement numDecodings");
    }

    public static void main(String[] args) {
        check("226", 3);
        check("06", 0);
        check("10", 1);
        check("100", 0);
        check("11106", 2);
        check("27", 1);
        System.out.println("All checks passed.");
    }

    private static void check(String digits, int expected) {
        int actual = numDecodings(digits);
        if (actual != expected) {
            String input = java.util.Arrays.deepToString(new Object[]{digits});
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
