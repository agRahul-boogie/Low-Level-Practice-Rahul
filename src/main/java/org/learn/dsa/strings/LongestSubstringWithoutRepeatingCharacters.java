package org.learn.dsa.strings;

import java.lang.reflect.Array;
import java.util.Arrays;

/**
 * Given a string s, return the length of its longest contiguous substring with no repeated
 * characters. The input can include English letters, digits, symbols, and spaces.
 *
 * <p><strong>Example</strong>
 * <pre>
 * "abba"  →  2
 * </pre>
 * Both ab and ba qualify. Each longer contiguous choice repeats b. Return the length of the
 * best choice.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * "pwwkew"  →  3
 * </pre>
 * The substring wke has three distinct characters. Choosing pwke would skip a character, so
 * it is ineligible. Spaces count as characters too.
 */
public class LongestSubstringWithoutRepeatingCharacters {
    public static int lengthOfLongestSubstring(String s) {
        // TODO: Write your solution here.
        if(s.length()==0) {
            return 0;
        }
        int i=0;
        int j=0;
        int max = 0;
        int[] arr = new int[256];
//        Arrays.fill(arr, -1);
        while(j < s.length()) {
            if(arr[s.charAt(j)] == 0) {
                arr[s.charAt(j)] = 1;
                max = Math.max(max, j-i+1);
                j++;
            }
            else {
                arr[s.charAt(i)] =0;
                i++;
            }

        }
        return max;
//        throw new UnsupportedOperationException("Implement lengthOfLongestSubstring");
    }

    public static void main(String[] args) {
        check("abba", 2);
        check("abcabcbb", 3);
        check("bbbbb", 1);
        check("pwwkew", 3);
        check("", 0);
        check(" ", 1);
        System.out.println("All checks passed.");
    }

    private static void check(String input, int expected) {
        int actual = lengthOfLongestSubstring(input);
        if (actual != expected) {
            throw new AssertionError("Input \"" + input + "\" expected "
                    + expected + " but got " + actual);
        }
    }
}
