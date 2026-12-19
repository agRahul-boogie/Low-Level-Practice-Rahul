package org.learn.dsa.dp;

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
        throw new UnsupportedOperationException("Implement isInterleave");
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
