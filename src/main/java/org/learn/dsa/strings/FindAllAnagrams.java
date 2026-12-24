package org.learn.dsa.strings;

import java.util.*;

/**
 * Find All Anagrams in a String
 * <p>
 * Return the zero-based starting positions of every contiguous substring that rearranges
 * to pattern. Return positions in increasing order.
 *
 * <p>Both strings contain lowercase English letters. The pattern is nonempty. Every letter
 * count must match exactly. Overlapping occurrences are allowed.
 *
 * <p><b>Worked example</b>
 * <pre>
 * text = "cbaebabacd"
 * pattern = "abc"
 * Return  [0, 6]
 * </pre>
 * The slices starting at 0 and 6 are cba and bac. Both contain exactly one a, one b and
 * one c.
 *
 * <p><b>Another case</b>
 * <pre>
 * text = "abab"
 * pattern = "ab"
 * Return  [0, 1, 2]
 * </pre>
 */
public class FindAllAnagrams {
    // Anagrams have the same length and the same count of each letter.
    // originalFreq holds the target counts. runningFreq tracks text[left..right].
    public static List<Integer> findAnagrams(String text, String pattern) {
        List<Integer> ans = new ArrayList<>();
        int[] originalFreq = new int[26];
        int[] runningFreq = new int[26];
        for (Character c : pattern.toCharArray()) {
            originalFreq[c - 'a']++;
        }
        int left = 0;
        for (int right = 0; right < text.length(); right++) {
            int c = text.charAt(right) - 'a';
            runningFreq[c]++;

            // Shrink before comparing so we check the newest window, even at the end of text.
            if (right - left + 1 > pattern.length()) {
                runningFreq[text.charAt(left) - 'a']--;
                left++;
            }
            // Comparing 26 counts takes constant time. Keep sliding by one to catch overlapping matches.
            if (Arrays.equals(originalFreq, runningFreq)) {
                ans.add(left);
            }
        }
        return ans;
    }


    public static List<Integer> findAnagramsOptimised(String text, String pattern) {
        List<Integer> ans = new ArrayList<>();
        // originalFreq[c] = copies needed by the pattern minus copies in the window.
        // Positive means missing, zero means exactly enough, negative means extra.
        // For pattern "aab" and window "aaa", a is -1 and b is +1, so we still need one b.
        int[] originalFreq = new int[26];
        for (Character c : pattern.toCharArray()) {
            originalFreq[c - 'a']++;
        }
        int left = 0;
        // Count all missing copies, including duplicates. An extra a cannot cancel a missing b.
        int remainingFreq = pattern.length();
        for (int right = 0; right < text.length(); right++) {
            int incoming = text.charAt(right) - 'a';

            // Before adding this letter, did we need it? Only then does it fill a gap.
            if (originalFreq[incoming] > 0) {
                remainingFreq--;
            }
            originalFreq[incoming]--;

            if (right - left + 1 > pattern.length()) {
                int outgoing = text.charAt(left) - 'a';
                // After removing this letter, do we need it again?
                // Going from -1 to 0 removes a spare copy. Going from 0 to 1 creates a gap.
                originalFreq[outgoing]++;
                if (originalFreq[outgoing] > 0) {
                    remainingFreq++;
                }

                left++;

            }
            // The window is now at most pattern.length() long. If nothing is missing,
            // every slot must hold a required letter, so the counts match exactly.
            if (remainingFreq == 0) {
                ans.add(left);
            }
        }
        return ans;
    }


    public static void main(String[] args) {
        check("cbaebabacd", "abc", List.of(0, 6));
        check("abab", "ab", List.of(0, 1, 2));
        check("a", "aa", List.of());
        System.out.println("All checks passed.");
    }

    private static void check(String text, String pattern, List<Integer> expected) {
        var actual = findAnagramsOptimised(text, pattern);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
