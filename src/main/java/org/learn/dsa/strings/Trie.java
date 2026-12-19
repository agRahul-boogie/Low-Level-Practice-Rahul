package org.learn.dsa.strings;

/**
 * Implement insert, search, and startsWith for non-empty lowercase English strings. search
 * requires an exact inserted word. startsWith checks whether at least one inserted word
 * begins with the given prefix. Duplicate inserts are allowed.
 *
 * <p><strong>Example</strong>
 * <pre>
 * insert("apple")
 * search("apple")    →  true
 * search("app")      →  false
 * startsWith("app")  →  true
 * </pre>
 * The stored word begins with app, but app has yet to be inserted as a complete word. A
 * prefix may also equal the entire stored word.
 *
 * <p><strong>Continuing with the same trie</strong>
 * <pre>
 * insert("app")
 * insert("app")
 * search("app")      →  true
 * search("apple")    →  true
 * startsWith("apt")  →  false
 * </pre>
 * Continue with the same trie. Inserting a shorter word preserves the longer one. Repeated
 * insertion leaves the lookup results unchanged.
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
