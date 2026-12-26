package org.learn.dsa.dp;

import java.util.Arrays;
import java.util.stream.Stream;

/**
 * Delete zero or more characters from text so that the remaining string reads the same
 * forward and backward. Return the greatest number of characters you can keep.
 *
 * <p>The kept characters must appear in their original order, but they may have gaps.
 * For example, deleting c from abca leaves aba, which reads the same in both directions.
 *
 * <p>The input contains 0 to 1,000 lowercase English letters. Return 0 for empty text. A
 * single letter has length 1.
 *
 * <p><b>Worked example</b>
 * <pre>
 * "bbbab"  →  4
 * </pre>
 * Skipping a leaves bbbb. The selected characters can have gaps as long as their order
 * is preserved.
 *
 * <p><b>Another case</b>
 * <pre>
 * "abc"  →  1
 * </pre>
 * Each character is a palindrome by itself. No longer choice reads the same in both
 * directions. An empty string returns 0.
 */
public class LongestPalindromicSubsequence {
    public static int longestPalindromeSubseq(String text) {
        String first = text;
        String second = new StringBuilder(first).reverse().toString();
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

    /** Memoize the best length in each inclusive range of the original string. */
    public static int longestPalindromeSubseqTwoPointers(String text) {
        int n = text.length();
        int[][] dp = new int[n][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return solveRange(text, 0, n - 1, dp);
    }

    private static int solveRange(String text, int left, int right, int[][] dp) {
        if (left > right) return 0;
        if (left == right) return 1;
        if (dp[left][right] != -1) return dp[left][right];

        if (text.charAt(left) == text.charAt(right)) {
            dp[left][right] = 2 + solveRange(text, left + 1, right - 1, dp);
        } else {
            int skipLeft = solveRange(text, left + 1, right, dp);
            int skipRight = solveRange(text, left, right - 1, dp);
            dp[left][right] = Math.max(skipLeft, skipRight);
        }
        return dp[left][right];
    }

    public static void main(String[] args) {
        check("bbbab", 4);
        check("cbbd", 2);
        check("agbdba", 5);
        check("abc", 1);
        check("", 0);
        System.out.println("All checks passed.");
    }

    private static void check(String text, int expected) {
        int lcs = longestPalindromeSubseq(text);
        int twoPointers = longestPalindromeSubseqTwoPointers(text);
        if (lcs != expected || twoPointers != expected) {
            throw new AssertionError(text + " expected " + expected
                    + " but got LCS=" + lcs + ", two pointers=" + twoPointers);
        }
    }
}
