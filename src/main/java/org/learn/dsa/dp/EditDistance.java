package org.learn.dsa.dp;

/**
 * Return the fewest edits needed to turn first into second.
 * Each edit inserts, deletes, or replaces one character.
 * Each string contains up to 500 lowercase English letters and may be empty.
 *
 * Example: "horse" to "ros" takes 3 edits. Replace h with r, then
 * delete the second r and finally delete e: horse -> rorse -> rose -> ros.
 */
public class EditDistance {
    public static int minDistance(String first, String second) {
        throw new UnsupportedOperationException("Implement minDistance");
    }

    public static void main(String[] args) {
        check("horse", "ros", 3);
        check("intention", "execution", 5);
        check("abc", "abc", 0);
        check("", "abc", 3);
        check("abc", "", 3);
        check("abc", "axc", 1);
        check("", "", 0);
        System.out.println("All checks passed.");
    }

    private static void check(String first, String second, int expected) {
        int actual = minDistance(first, second);
        if (actual != expected) {
            String input = first + " -> " + second;
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
