package org.learn.dsa.greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * Partition Labels
 *
 * Cut text into as many consecutive nonempty pieces as possible while keeping all
 * occurrences of each letter in one piece. Return the piece lengths from left to right.
 *
 * <p>The pieces must reconstruct the entire lowercase string. A letter may repeat in its
 * piece but cannot occur in another piece. Empty input returns no pieces.
 *
 * <p><b>Worked example</b>
 * <pre>
 * text = "abaccd"
 * Return  [3, 2, 1]
 * </pre>
 * The cuts aba / cc / d work. Both a characters force the b between them to stay in the
 * first piece. The two c characters cannot be separated.
 *
 * <p><b>Another case</b>
 * <pre>
 * text = "ababcbacadefegdehijhklij"
 * Return  [9, 7, 8]
 * </pre>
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
