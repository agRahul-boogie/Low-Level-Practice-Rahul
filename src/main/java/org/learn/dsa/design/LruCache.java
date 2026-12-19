package org.learn.dsa.design;

import java.util.HashMap;
import java.util.Map;

/**
 * Design a least-recently-used cache. The constructor takes a positive capacity, the maximum
 * number of distinct integer keys the cache can hold. Values are nonnegative integers.
 *
 * <ul>
 *   <li>{@code get(key)} returns the stored value and marks the key as most recently used.
 *       A missing key returns -1 without changing the cache.</li>
 *   <li>{@code put(key, value)} inserts or updates a key and marks it as most recently used.
 *       An update keeps the same size. A new key in a full cache evicts the least recently used key.</li>
 * </ul>
 *
 * <p>Aim for O(1) average time per operation and O(capacity) space.
 *
 * <p><strong>Example</strong>
 * <pre>
 * capacity = 2
 * put(1, 10)     [1]
 * put(2, 20)     [2, 1]
 * get(1)  → 10  [1, 2]
 * put(3, 30)     [3, 1]
 * get(2)  → -1  [3, 1]
 * </pre>
 * The brackets show keys from most to least recently used. Reading key 1 protects it from
 * eviction. Inserting key 3 evicts key 2. A failed lookup leaves the order unchanged.
 *
 * <p><strong>Continuing with the same cache</strong>
 * <pre>
 * put(1, 99)     [1, 3]
 * put(4, 40)     [4, 1]
 * get(1)  → 99  [1, 4]
 * get(3)  → -1  [1, 4]
 * </pre>
 * Continue with the same cache. Updating key 1 replaces its value and refreshes its position
 * without evicting anything. The next new key evicts 3.
 */
public class LruCache {
    public static class Node {

        int key;
        int data;
        Node next;
        Node prev;

        public Node(int key, int data) {
            this.key = key;
            this.data = data;
        }

    }
    Map<Integer, Node> cache;
    int capacity;
    Node head;
    Node tail;

    public LruCache(int capacity) {
        this.capacity = capacity;
        cache = new HashMap<>();
        head = new Node(-1, -1);
        tail = new Node(-1, -1);
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node node = cache.get(key);
        if (node == null) return -1;

        remove(node);
        addFirst(node);
        return node.data;
    }

    public void put(int key, int value) {
        Node node = cache.get(key);
        if (node != null) {
            remove(node);
            node.data = value;
        } else {
            if (cache.size() == capacity) {
                Node lru = tail.prev;
                remove(lru);
                cache.remove(lru.key);
            }
            node = new Node(key, value);
            cache.put(key, node);
        }
        addFirst(node);
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addFirst(Node node) {
        Node first = head.next;
        node.prev = head;
        node.next = first;
        first.prev = node;
        head.next = node;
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
