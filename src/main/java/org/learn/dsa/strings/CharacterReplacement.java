package org.learn.dsa.strings;

import java.util.Arrays;
import java.util.Objects;

/**
 * Longest Repeating Character Replacement
 *
 * You may replace up to k letters in text with any uppercase English letters. Return the
 * greatest length of a contiguous block that can be made entirely one letter.
 *
 * <p>Each changed position costs one replacement. The block may start anywhere. k is
 * nonnegative and unused replacements are allowed. Empty input gives 0.
 *
 * <p><b>Worked example</b>
 * <pre>
 * text = "AABABBA"
 * k = 1
 * Return  4
 * </pre>
 * In the first four letters AABA, changing B to A creates a block of four. No block of
 * five can be made uniform with just one change.
 *
 * <p><b>Another case</b>
 * <pre>
 * text = "ABAB"
 * k = 2
 * Return  4
 * </pre>
 */

/**
 * Watch this if get confused: https://takeuforward.org/practice/dsa/longest-repeating-character-replacement?category=longest-and-smallest-window-problems&source=strivers-a2z-dsa-sheet&tab=solution&solution=optimal
 */
public class CharacterReplacement {

    public static int characterReplacementSimple(String text, int k) {
        int[] freq = new int[26];
        int left = 0;
        int maxLength = 0;
        int maxFrequency = 0;

        for (int right = 0; right < text.length(); right++) {
            int index = text.charAt(right) - 'A';
            freq[index]++;

            maxFrequency = Math.max(maxFrequency, freq[index]);

            while (right - left + 1 - maxFrequency > k) {
                freq[text.charAt(left) - 'A']--;
                left++;
                maxFrequency = 0;
                for (int count : freq) {
                    maxFrequency = Math.max(maxFrequency, count);
                }
            }

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static int characterReplacement(String text, int k) {
        int[] freq = new int[26];
        int maxFreq = 0;
        int maxLength = 0;
        int left = 0;
        for(int right=0; right<text.length(); right++) {
            freq[text.charAt(right)-'A']++;
            maxFreq = Math.max(maxFreq, freq[text.charAt(right)-'A']);
            if(right - left + 1 - maxFreq >k) {
                freq[text.charAt(left)-'A']--;
                left++;
            }
            maxLength = Math.max(maxLength, right-left+1);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        check("AABABBA", 1, 4);
        check("ABAB", 2, 4);
        check("ABBB", 0, 3);
        check("", 0, 0);
        System.out.println("All checks passed.");
    }

    private static void check(String text, int k, int expected) {
        var actual = characterReplacement(text, k);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
