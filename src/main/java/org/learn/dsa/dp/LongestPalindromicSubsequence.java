package org.learn.dsa.dp;

/**
 * Return the longest length of a subsequence that reads the same forward and backward. A
 * subsequence preserves order and may skip characters. The input contains up to 1,000
 * lowercase English letters and may be empty.
 *
 * <p><strong>Example</strong>
 * <pre>
 * "bbbab"  →  4
 * </pre>
 * Skipping a leaves bbbb. The selected characters can have gaps as long as their order is
 * preserved.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * "abc"  →  1
 * </pre>
 * Each character is a palindrome by itself. No longer choice reads the same in both
 * directions. An empty string returns 0.
 */
public class LongestPalindromicSubsequence {
    public static int longestPalindromeSubseq(String text) {
        throw new UnsupportedOperationException("Implement longestPalindromeSubseq");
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
        int actual = longestPalindromeSubseq(text);
        if (actual != expected) {
            String input = java.util.Arrays.deepToString(new Object[]{text});
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
