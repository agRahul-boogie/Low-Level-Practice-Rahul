package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * Imagine reading first and second from left to right with a separate cursor for each.
 * Can you produce merged by repeatedly copying the next unread character from either
 * string?
 *
 * <p>Each copy advances only the cursor you chose. You may switch strings as often as
 * you like. Return true only if you produce merged exactly and use every character of
 * both sources once.
 *
 * <p>If both sources offer the same letter, either occurrence may be used. All strings
 * contain lowercase English letters and may be empty. Each source has at most 100
 * letters and merged has at most 200.
 *
 * <p><b>Worked example</b>
 * <pre>
 * "ab", "cd", merged = "acbd"  →  true
 * </pre>
 * Reading positions 1 and 3 gives ab. Positions 2 and 4 give cd. You can switch sources
 * at any time.
 *
 * <p><b>Another case</b>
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
