package org.learn.dsa.strings;

/**
 * Build a prefix tree that starts empty and remembers words across calls. A prefix
 * consists of the first one or more letters of a word. For example, app is a prefix of
 * apple, while ppl is only an interior substring.
 *
 * <p>insert(word) stores the entire word. Inserting the same word again is allowed. A
 * shorter word and a longer word beginning with it can both be stored.
 *
 * <p>search(word) returns true only for a complete word that was inserted.
 * startsWith(prefix) returns true if any stored word begins with that prefix, including
 * when the prefix equals a complete word.
 *
 * <p>All arguments are nonempty lowercase English strings. Both queries return false on
 * an empty trie. Aim for O(L) time per call for an argument of length L.
 *
 * <p><b>Worked example</b>
 * <pre>
 * insert("apple")
 * search("apple")    →  true
 * search("app")      →  false
 * startsWith("app")  →  true
 * </pre>
 * The stored word begins with app, but app has yet to be inserted as a complete word. A
 * prefix may also equal the entire stored word.
 *
 * <p><b>Continuing the example</b>
 * <pre>
 * insert("app")
 * insert("app")
 * search("app")      →  true
 * search("apple")    →  true
 * startsWith("apt")  →  false
 * </pre>
 * Inserting a shorter word preserves the longer one. Repeated insertion leaves the
 * lookup results unchanged.
 */
public class Trie {
    public void insert(String word) {
        throw new UnsupportedOperationException("Implement insert");
    }

    public boolean search(String word) {
        throw new UnsupportedOperationException("Implement search");
    }

    public boolean startsWith(String prefix) {
        throw new UnsupportedOperationException("Implement startsWith");
    }

    public static void main(String[] args) {
        var trie = new Trie();
        check(trie.startsWith("a"), false);
        trie.insert("apple");
        trie.insert("apple");
        check(trie.search("apple"), true);
        check(trie.startsWith("app"), true);
        check(trie.search("app"), false);
        trie.insert("app");
        check(trie.search("app"), true);
        check(trie.search("apple"), true);
        check(trie.startsWith("ape"), false);
        System.out.println("All checks passed.");
    }

    private static void check(boolean actual, boolean expected) {
        if (actual != expected) throw new AssertionError("Expected " + expected);
    }
}
