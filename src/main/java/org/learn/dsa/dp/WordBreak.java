package org.learn.dsa.dp;

/**
 * Return whether text can be split into one or more dictionary words.
 * Words can be reused. The text has 1 to 300 lowercase English letters.
 * The dictionary contains 1 to 1,000 non-empty lowercase words, each at
 * most 20 characters long.
 *
 * Example: "applepenapple" with ["apple","pen"] returns true.
 */
public class WordBreak {
    public static boolean wordBreak(String text, java.util.List<String> dictionary) {
        throw new UnsupportedOperationException("Implement wordBreak");
    }

    public static void main(String[] args) {
        check("leetcode", java.util.List.of("leet", "code"), true);
        check("applepenapple", java.util.List.of("apple", "pen"), true);
        check("catsandog", java.util.List.of("cats", "dog", "sand", "and", "cat"), false);
        check("cars", java.util.List.of("car", "ca", "rs"), true);
        check("a", java.util.List.of("b"), false);
        System.out.println("All checks passed.");
    }

    private static void check(String text, java.util.List<String> dictionary, boolean expected) {
        boolean actual = wordBreak(text, dictionary);
        if (actual != expected) {
            String input = java.util.Arrays.deepToString(new Object[]{text, dictionary});
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
