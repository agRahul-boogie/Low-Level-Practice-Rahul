package org.learn.dsa.graphs;

/**
 * Return the length of the shortest sequence from beginWord to endWord,
 * counting both endpoints. Adjacent words differ in exactly one letter.
 * Every word after the first must belong to the supplied dictionary.
 * Return 0 if no sequence exists. The distinct endpoints and all dictionary
 * words have the same positive length and contain lowercase English letters.
 *
 * Example: with beginWord = "hit", endWord = "cog", and dictionary
 * ["hot", "dot", "dog", "lot", "log", "cog"], return 5. One shortest
 * sequence is hit, hot, dot, dog, cog. Each step changes one letter.
 */
public class WordLadder {
    public static int ladderLength(String beginWord, String endWord, java.util.List<String> dictionary) {
        throw new UnsupportedOperationException("Implement ladderLength");
    }

    public static void main(String[] args) {
        check("hit", "cog", java.util.List.of("hot", "dot", "dog", "lot", "log", "cog"), 5);
        check("hit", "cog", java.util.List.of("hot", "dot", "dog", "lot", "log"), 0);
        check("hit", "cog", java.util.List.of("hot", "cog"), 0);
        check("hit", "hot", java.util.List.of("hot"), 2);
        check("a", "c", java.util.List.of("b", "c"), 2);
        check("a", "c", java.util.List.of(), 0);
        System.out.println("All checks passed.");
    }

    private static void check(String first, String last, java.util.List<String> words, int expected) {
        if (ladderLength(first, last, words) != expected) {
            throw new AssertionError(first + " -> " + last + " expected " + expected);
        }
    }
}
