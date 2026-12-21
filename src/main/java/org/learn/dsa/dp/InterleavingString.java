package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * Decide whether merged can be formed by using every character from first and second exactly
 * once, preserving the order within each source. Both source strings have at most 100
 * lowercase English letters; merged has at most 200. Any string may be empty.
 *
 * <p><strong>Example</strong>
 * <pre>
 * "ab", "cd", merged = "acbd"  →  true
 * </pre>
 * Reading positions 1 and 3 gives ab. Positions 2 and 4 give cd. You can switch sources at
 * any time.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * "ab", "cd", merged = "adbc"  →  false
 * </pre>
 * All four letters appear, but d precedes c. This reverses the required order within the
 * second string.
 */
public class InterleavingString {
    public static boolean isInterleave(String first, String second, String merged) {
        if(merged.length() != first.length() + second.length()) return false;

        Boolean[][] dp = new Boolean[first.length()+1][second.length()+1];

        return isInterleave(first, second, merged, 0, 0, dp);
    }

    private static boolean isInterleave(String first, String second, String merged, int i, int j, Boolean[][]dp) {
        //base case
        if(i>= first.length() && j>= second.length()) {
            return true;
        }
        // memoization
        else if(dp[i][j] != null) {
            return dp[i][j];
        }
        else {
            boolean ans = false;
            if(i<first.length() && first.charAt(i) == merged.charAt(i+j)) {
                ans = isInterleave(first, second, merged, i+1, j, dp);
            }
            if(j<second.length() && second.charAt(j) == merged.charAt(i+j)) {
                ans = ans || isInterleave(first, second, merged, i, j+1, dp);
            }
            return dp[i][j] = ans;
        }
    }

    public static void main(String[] args) {
        check("ab", "cd", "acbd", true);
        check("ab", "cd", "adbc", false);
        check("aabcc", "dbbca", "aadbbcbcac", true);
        check("aabcc", "dbbca", "aadbbbaccc", false);
        check("", "", "", true);
        check("a", "", "aa", false);
        System.out.println("All checks passed.");
    }

    private static void check(String first, String second, String merged, boolean expected) {
        boolean actual = isInterleave(first, second, merged);
        if (actual != expected) {
            String input = java.util.Arrays.deepToString(new Object[]{first, second, merged});
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
