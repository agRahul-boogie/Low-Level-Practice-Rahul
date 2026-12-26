package org.learn.dsa.greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * <b>Partition Labels</b>
 * <p>Place cuts between letters of a lowercase string to make as many nonempty pieces as
 * possible. Every occurrence of a particular letter must belong to a single piece. Keep the
 * original order and use every character exactly once.
 *
 * <p>Return the lengths of the pieces from left to right. A letter may repeat within its piece.
 * <pre>
 * text = "abaccd"
 *
 * a | ba | cc | d     Invalid. The two a characters are in different pieces.
 * aba | ccd           Valid, but the last piece can be split again.
 * aba | cc | d        Best. No piece can be split further.
 * Return              [3, 2, 1]
 * </pre>
 * <p>Both a characters force the b between them into the same piece. The two c characters must
 * also stay together. The final d occurs nowhere else.
 *
 * <p>For "ababcbacadefegdehijhklij", the pieces are "ababcbaca", "defegde" and "hijhklij". Return
 * [9, 7, 8]. For "aaaa" return [4]. For an empty string return an empty list. Aim for O(n) time.
 */
public class PartitionLabels {
    public static List<Integer> partitionLabels(String text) {
        int[] lastOccurrence = new int[26];
        for(int i=0; i<text.length(); i++) {
            int c = text.charAt(i) - 'a';
            lastOccurrence[c] = i;
        }
        int end =0;
        int lastIndex =-1;
        List<Integer> ans = new ArrayList<>();
        for(int i=0; i<text.length(); i++) {
            int c = text.charAt(i) - 'a';
            end = Math.max(end, lastOccurrence[c]);
            if(end == i) {
                ans.add(i - lastIndex);
                lastIndex = i;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        check("abaccd", List.of(3, 2, 1));
        check("ababcbacadefegdehijhklij", List.of(9, 7, 8));
        check("aaaa", List.of(4));
        System.out.println("All checks passed.");
    }

    private static void check(String text, List<Integer> expected) {
        var actual = partitionLabels(text);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
