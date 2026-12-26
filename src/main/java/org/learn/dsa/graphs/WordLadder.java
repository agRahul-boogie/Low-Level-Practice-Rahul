package org.learn.dsa.graphs;

import java.sql.Array;
import java.util.*;

/**
 * Transform beginWord into endWord by replacing exactly one letter at a time. Return the
 * number of words in the shortest valid sequence, including both endpoints.
 *
 * <p>Each replacement must produce a word in dictionary. This includes endWord. Only
 * beginWord may be outside the dictionary. You cannot insert, delete or rearrange
 * letters.
 *
 * <p>Return 0 if there is no valid sequence. The endpoints are distinct. All words have
 * the same positive length and use lowercase English letters.
 *
 * <p><b>Worked example</b>
 * <pre>
 * beginWord = "hit", endWord = "cog"
 * dictionary = ["hot", "dot", "dog", "lot", "log", "cog"]
 * Shortest length = 5
 * </pre>
 * One shortest sequence is hit → hot → dot → dog → cog. Four changes produce five words.
 * The starting word may be absent from the dictionary.
 *
 * <p><b>Another case</b>
 * <pre>
 * beginWord = "hit", endWord = "cog"
 * dictionary = ["hot", "dot", "dog"]
 * Shortest length = 0
 * </pre>
 * Even though dog differs from cog by one letter, the final word must also be in the
 * dictionary.
 */
public class WordLadder {
    public static int ladderLength(String beginWord, String endWord, List<String> dictionary) {

        Queue<String> queue = new ArrayDeque<>();
        queue.add(beginWord);
        int length = 1;
        Set<String> remaining = new HashSet<>(dictionary);
        remaining.remove(beginWord);
        while(!queue.isEmpty()) {

            int levelSize = queue.size();
            for(int k =0; k<levelSize; k++) {
                String currentWord = queue.poll();
                char[] arr = currentWord.toCharArray();
                for(int i=0; i<currentWord.length(); i++) {
                    char original = arr[i];
                    for(char j = 'a'; j<='z'; j++) {
                        if (j == original) continue;
                        arr[i] = j;
                        String nextWord = new String(arr);
                        if (remaining.remove(nextWord)) {
                            if(nextWord.equals(endWord)){
                                return length+1;
                            }
                            queue.add(nextWord);
                        }
                    }
                    arr[i] = original;
                }

            }
            length++;
        }


        return 0;
    }

    public static void main(String[] args) {
        check("hit", "cog", List.of("hot", "dot", "dog", "lot", "log", "cog"), 5);
        check("hit", "cog", List.of("hot", "dot", "dog", "lot", "log"), 0);
        check("hit", "cog", List.of("hot", "cog"), 0);
        check("hit", "hot", List.of("hot"), 2);
        check("a", "c", List.of("b", "c"), 2);
        check("a", "c", List.of(), 0);
        System.out.println("All checks passed.");
    }

    private static void check(String first, String last, List<String> words, int expected) {
        if (ladderLength(first, last, words) != expected) {
            throw new AssertionError(first + " -> " + last + " expected " + expected);
        }
    }
}
