package org.learn.dsa.linkedlists;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * <b>Merge K Sorted Lists</b>
 * <p>You receive an array of k head pointers. Following next from any head gives values in
 * nondecreasing order. Return one head from which the caller can visit every input occurrence in
 * nondecreasing order.
 *
 * <p>The lists share no nodes. You may relink their nodes. Keep duplicate values, even when they
 * come from different lists.
 * <pre>
 * lists[0]     1 → 4 → 5
 * lists[1]     1 → 3 → 4
 * lists[2]     2 → 6
 *
 * Return       1 → 1 → 2 → 3 → 4 → 4 → 5 → 6 → null
 * </pre>
 * <p>There are eight nodes in total. Both 1s come before 2, and both 4s come between 3 and 5.
 * Either order among nodes with equal values is valid.
 *
 * <p>A null entry represents an empty list. For [null, [2, 2], null], return 2 → 2 → null. If the
 * array is empty or all heads are null, return null.
 *
 * <p>For N nodes across k lists, aim for O(N log k) merge time and O(k) extra space.
 */
public class MergeKSortedLists {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode mergeKLists(ListNode[] lists) {

        PriorityQueue<ListNode> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a.val));
        for(ListNode node: lists) {
            if(node != null)
                minHeap.offer(node);
        }
        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;
        while(!minHeap.isEmpty()) {
            ListNode smallest = minHeap.poll();
            tail.next = smallest;
            tail = smallest;
            if(smallest.next !=null) minHeap.offer(smallest.next);
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        check(new ListNode[]{list(1, 4, 5), list(1, 3, 4), list(2, 6)}, new int[]{1, 1, 2, 3, 4, 4, 5, 6});
        check(new ListNode[]{}, new int[]{});
        check(new ListNode[]{list(), list(-1, 2)}, new int[]{-1, 2});
        System.out.println("All checks passed.");
    }

    private static ListNode list(int... values) {
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            ListNode item = new ListNode(values[i]);
            item.next = head;
            head = item;
        }
        return head;
    }

    private static void check(ListNode[] lists, int[] expected) {
        ListNode actual = mergeKLists(lists);
        for (int value : expected) {
            if (actual == null || actual.val != value) throw new AssertionError("Expected " + value);
            actual = actual.next;
        }
        if (actual != null) throw new AssertionError("Cycle or extra node");
    }
}
