package org.learn.dsa.design;

/**
 * Implement a fixed-capacity least-recently-used cache for integer keys and
 * nonnegative integer values. get returns -1 if absent. A successful get
 * or any put makes the key most recently used. When inserting into a full
 * cache, evict the least recently used key. Updating a key keeps its slot.
 * Capacity is positive. Aim for O(1) average time per operation.
 *
 * Example: with capacity 2, put(1, 10), put(2, 20), then get(1) returns 10
 * and makes key 1 most recent. After put(3, 30), get(2) returns -1 because
 * key 2 was evicted.
 */
public class LruCache {
    public LruCache(int capacity) {
        throw new UnsupportedOperationException("Implement constructor");
    }

    public int get(int key) {
        throw new UnsupportedOperationException("Implement get");
    }

    public void put(int key, int value) {
        throw new UnsupportedOperationException("Implement put");
    }

    public static void main(String[] args) {
        var cache = new LruCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        check(cache.get(1), 10);
        cache.put(3, 30);
        check(cache.get(2), -1);
        cache.put(1, 11);
        cache.put(4, 40);
        check(cache.get(3), -1);
        check(cache.get(1), 11);
        check(cache.get(4), 40);

        var single = new LruCache(1);
        single.put(1, 0);
        single.put(1, 8);
        check(single.get(1), 8);
        single.put(2, 9);
        check(single.get(1), -1);
        check(single.get(2), 9);
        System.out.println("All checks passed.");
    }

    private static void check(int actual, int expected) {
        if (actual != expected) throw new AssertionError("Expected " + expected + " but got " + actual);
    }
}
