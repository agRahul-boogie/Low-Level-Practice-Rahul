package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * Return the greatest number of characters you can keep in both first and second so that
 * the two remaining strings are identical.
 *
 * <p>You may delete any characters independently from either string. Preserve the order
 * of the characters you keep. Each occurrence may be used once, and consecutive matches
 * may have gaps in either input.
 *
 * <p>Both inputs have up to 1,000 lowercase English letters and may be empty. Return 0
 * if they share no character.
 *
 * <p><b>Worked example</b>
 * <pre>
 * "abcde", "ace"  →  3
 * </pre>
 * Skipping b and d leaves ace in the same order in both strings. Return the number of
 * matched characters.
 *
 * <p><b>Another case</b>
 * <pre>
 * "abc", "cba"  →  1
 * </pre>
 * Every letter appears in both strings, but no pair appears in the same order. If either
 * string is empty the answer is 0.
 */
public class LongestCommonSubsequence {
    public static int longestCommonSubsequence(String first, String second) {
        int dp[][] = new int[first.length()+1][second.length()+1];
        Arrays.stream(dp).forEach(d ->Arrays.fill(d, -1));
        return longestCommonSubsequence(first, second, 0, 0, dp);
    }

    public static int longestCommonSubsequence(String first, String second, int i, int j, int[][] dp) {
        //
        if(i>first.length()-1 || j>second.length()-1 ) {
            return 0;
        }
        else if(dp[i][j] != -1) {
            return dp[i][j];
        }
        else {
            int l;
            if(first.charAt(i) == second.charAt(j)) {
                 l =1+ longestCommonSubsequence(first, second, i+1, j+1, dp);
            }
            else{
                l = Math.max(longestCommonSubsequence(first, second, i+1, j, dp),
                        longestCommonSubsequence(first, second, i, j+1, dp));
            }
            return dp[i][j] = l;
        }
    }

    public static void main(String[] args) {
        check("abcde", "ace", 3);
        check("abc", "abc", 3);
        check("abc", "def", 0);
        check("abc", "cba", 1);
        check("aa", "aaaa", 2);
        check("", "abc", 0);
        System.out.println("All checks passed.");
    }

    private static void check(String first, String second, int expected) {
        int actual = longestCommonSubsequence(first, second);
        if (actual != expected) {
            throw new AssertionError(first + ", " + second + " expected " + expected + " but got " + actual);
        }
    }
}
