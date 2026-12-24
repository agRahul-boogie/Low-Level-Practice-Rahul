package org.learn.dsa.strings;

import java.util.Arrays;
import java.util.Objects;

/**
 * Minimum Window Substring
 *
 * Find the shortest contiguous part of text containing every character in required. Return
 * the actual substring, or the empty string if no window exists.
 *
 * <p>Letters are case-sensitive. Repeated letters in required must appear at least as many
 * times in the window. Order within the window is unrestricted. For ties choose the
 * earliest start. required is nonempty.
 *
 * <p><b>Worked example</b>
 * <pre>
 * text = "ADOBECODEBANC"
 * required = "ABC"
 * Return  "BANC"
 * </pre>
 * BANC contains A, B and C in four characters. The earlier match ADOBEC uses six
 * characters. For AA you must find two separate occurrences.
 *
 * <p><b>Another case</b>
 * <pre>
 * text = "a"
 * required = "aa"
 * Return  ""
 * </pre>
 */
public class MinimumWindowSubstring {
    public static String minWindow(String text, String required) {
        // For ASCII input, needed[c] = required copies minus copies in the window.
        // Positive means missing, zero means enough, negative means extra.
        int[] needed = new int[128];
        for (int i = 0; i < required.length(); i++) {
            needed[required.charAt(i)]++;
        }

        // Count missing copies, including duplicates. For "AAB" we start at 3.
        int remaining = required.length();
        int left = 0;
        int start = 0;
        int minLength = Integer.MAX_VALUE;

        for (int right = 0; right < text.length(); right++) {
            char incoming = text.charAt(right);
            // Before adding this character, did we need it?
            if (needed[incoming] > 0) {
                remaining--;
            }
            // Even an unrelated X goes from 0 to -1 so removing it later restores 0.
            needed[incoming]--;

            // While valid, record the window before removing a potentially essential copy.
            while (remaining == 0) {
                int length = right - left + 1;
                if (length < minLength) { // Keep the earliest window on ties.
                    minLength = length;
                    start = left;
                }

                char outgoing = text.charAt(left);
                needed[outgoing]++;
                // After removal, -1 to 0 means we lost a spare. 0 to 1 means we need it again.
                if (needed[outgoing] > 0) {
                    remaining++;
                }
                left++;
            }
        }
        return minLength == Integer.MAX_VALUE ? "" : text.substring(start, start + minLength);
    }

    public static void main(String[] args) {
        check("ADOBECODEBANC", "ABC", "BANC");
        check("a", "aa", "");
        check("ABAAC", "AA", "AA");
        check("abxba", "ab", "ab");
        check("AAABBC", "ABC", "ABBC");
        check("X!aA", "Aa", "aA");
        check("", "A", "");
        System.out.println("All checks passed.");
    }

    private static void check(String text, String required, String expected) {
        var actual = minWindow(text, required);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
