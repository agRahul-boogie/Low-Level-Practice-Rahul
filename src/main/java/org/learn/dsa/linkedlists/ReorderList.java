package org.learn.dsa.linkedlists;

import java.util.HashMap;
import java.util.Objects;

/**
 * <b>Reorder List</b>
 * <p>You receive the head of a singly linked list. Change its next links so that walking from the
 * original head visits the first node, then the last, then the second, then the second-to-last.
 * Continue inward until every node has been visited once.
 *
 * <p>The method returns void. The caller still holds the original head and will follow its links
 * after your method returns. Keep every original node and its value. The final node must point to
 * null.
 * <pre>
 * Letters identify node objects, even when their values are equal.
 * Before    A → B → C → D → E → null
 * After     A → E → B → D → C → null
 *
 * Before    A → B → C → D → null
 * After     A → D → B → C → null
 * </pre>
 * <p>With five nodes, A and E are the outer pair, B and D are the next pair, and C is left alone.
 * Append C once. With four nodes, the second pair finishes the list.
 *
 * <p>If the input values are [7, 7, 7, 7], the values look unchanged. The second node must still
 * be the original fourth node. Empty lists and lists of one or two nodes stay as they are.
 *
 * <p>Aim for O(n) time and O(1) extra space.
 */
public class ReorderList {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    public static void reorderList(ListNode head) {
        if(head == null) return;
        ListNode slow = head;
        ListNode fast = head.next;
        while(fast !=null && fast.next !=null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode head1 = head;
        ListNode head2 = reverse(slow.next);
        slow.next = null;
        while(head1 !=null && head2 !=null) {
            ListNode next1 = head1.next;
            ListNode next2 = head2.next;
            head1.next = head2;
            head2.next = next1;
            head1 = next1;
            head2 = next2;
        }

    }

    public static ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while(curr!=null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public static void main(String[] args) {
        check(list(1, 2, 3, 4, 5), new int[]{1, 5, 2, 4, 3});
        check(list(1, 2, 3, 4), new int[]{1, 4, 2, 3});
        check(list(9), new int[]{9});
        check(list(), new int[]{});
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

    private static void check(ListNode head, int[] expected) {
        var nodes = new HashMap<ListNode, Integer>();
        for (var p = head; p != null; p = p.next) nodes.put(p, p.val);
        reorderList(head);
        ListNode actual = head;
        for (int value : expected) {
            if (actual == null || actual.val != value) throw new AssertionError("Expected " + value);
            if (!Objects.equals(nodes.remove(actual), value)) throw new AssertionError("Node changed");
            actual = actual.next;
        }
        if (actual != null) throw new AssertionError("Cycle or extra node");
    }
}
