package org.learn.dsa.linkedlists;


/**
 * Linked List Cycle II
 *
 * Return the first node reached more than once when following next from head. Return null
 * if the list ends. Do not change any links.
 *
 * <p>The starter test supplies values and a zero-based position. A position of -1 means the
 * tail points to null. Otherwise it points to that position. Your method receives only
 * head. Return the original node by reference. Aim for constant extra space.
 *
 * <p><b>Worked example</b>
 * <pre>
 * values = [3, 2, 0, -4]
 * tail link index = 1
 * Return  node at position 1
 * </pre>
 * After 3, 2, 0 and -4, the next node is the original 2 at position 1. Two different nodes
 * with equal values do not by themselves form a cycle.
 *
 * <p><b>Another case</b>
 * <pre>
 * values = [7, 7]
 * tail link index = -1
 * Return  null
 * </pre>
 */
public class LinkedListCycleII {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode detectCycle(ListNode head) {

        // detect the cycle using slow and fast pointer

        ListNode slow = head;
        ListNode fast = head;
        while(fast!=null && fast.next!=null) {
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast) break;
        }
        if(fast==null || fast.next==null) return null;

        slow = head;
        while(slow!=fast){
            slow = slow.next;
            fast = fast.next;
        }

        return fast;

    }

    public static void main(String[] args) {
        check(new int[]{3, 2, 0, -4}, 1, 1);
        check(new int[]{7, 7}, -1, -1);
        check(new int[]{5}, 0, 0);
        check(new int[]{}, -1, -1);
        System.out.println("All checks passed.");
    }

    private static void check(int[] values, int pos, int expectedIndex) {
        ListNode[] nodes = new ListNode[values.length];
        for (int i = 0; i < values.length; i++) {
            nodes[i] = new ListNode(values[i]);
            if (i > 0) nodes[i - 1].next = nodes[i];
        }
        ListNode expected = expectedIndex < 0 ? null : nodes[expectedIndex];
        if (pos >= 0) nodes[nodes.length - 1].next = nodes[pos];
        ListNode answer = detectCycle(nodes.length == 0 ? null : nodes[0]);
        if (answer != expected) throw new AssertionError("Expected entry at " + pos);
        for (int i = 0; i < nodes.length; i++) {
            if (nodes[i].next != (i + 1 < nodes.length ? nodes[i + 1] : expected))
                throw new AssertionError("Original link changed");
        }
    }
}
