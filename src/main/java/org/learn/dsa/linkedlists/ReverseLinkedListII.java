package org.learn.dsa.linkedlists;

import java.util.List;

/**
 * Given the head of a singly linked list, reverse the section from position left through
 * position right, including both ends. Return the head of the resulting list.
 *
 * <p>The head is position 1. Reconnect the same node objects by changing their next
 * links. Leave their values untouched. Nodes outside the section retain their original
 * relative order.
 *
 * <p>Both positions are valid and 1 ≤ left ≤ right ≤ list length. Reversing from
 * position 1 may change the head. Aim for one pass and constant extra space.
 *
 * <p><b>Worked example</b>
 * <pre>
 * 1 → 2 → 3 → 4 → 5, left = 2, right = 4
 * 1 → 4 → 3 → 2 → 5
 * </pre>
 * The nodes at positions 2 through 4 reverse order. The original first and last nodes
 * stay in place. Change the links while preserving node identities.
 *
 * <p><b>Another case</b>
 * <pre>
 * 1 → 2 → 3, left = 1, right = 2
 * 2 → 1 → 3
 * </pre>
 * Return the original second node as the new head. When both positions are equal, the
 * entire list stays unchanged.
 */
public class ReverseLinkedListII {
    public static class ListNode {
        public final int value;
        public ListNode next;

        public ListNode(int value) {
            this.value = value;
        }
    }

    public static ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode leftLeftNode = dummy;
        for(int i=1; i<left; i++) {
            leftLeftNode = leftLeftNode.next;
        }

        ListNode prev = null;
        ListNode leftNode = leftLeftNode.next;
        ListNode curr = leftNode;
        for(int i=left; i<=right; i++) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        leftLeftNode.next = prev;
        leftNode.next = curr;
        return dummy.next;

    }

    public static ListNode reverseBetween1(ListNode head, int left, int right) {
        ListNode prev = null;
        ListNode leftNode = null;
        ListNode rightNode = null;
        ListNode next = head;
        int count = 1;
        while (next != null) {
            if (count == left) {
                leftNode = next;
                break;
            }
            prev = next;
            next = next.next;
            count++;
        }
        while (next != null) {
            if (count == right) {
                rightNode = next;
                break;
            }
            next = next.next;
            count++;

        }
        next = rightNode.next;
        rightNode.next = null;
        if (prev != null) {
            prev.next = reverseLL(leftNode);
        } else {
            head = reverseLL(leftNode);
        }
        leftNode.next = next;
        return head;
    }

    public static ListNode reverseLL(ListNode head) {
        if(head == null) return head;
        ListNode curr = head;
        ListNode prev = null;
        ListNode next;
        while(curr!=null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }




        public static void main(String[] args) {
        check(5, 2, 4, 1, 4, 3, 2, 5);
        check(3, 1, 3, 3, 2, 1);
        check(4, 3, 4, 1, 2, 4, 3);
        check(3, 2, 2, 1, 2, 3);
        check(1, 1, 1, 1);
        System.out.println("All checks passed.");
    }

    private static void check(int size, int left, int right, int... order) {
        var nodes = new ListNode[size];
        for (int i = 0; i < size; i++) {
            nodes[i] = new ListNode(i + 1);
            if (i > 0) nodes[i - 1].next = nodes[i];
        }
        var current = reverseBetween(nodes[0], left, right);
        for (int index : order) {
            if (current != nodes[index - 1]) throw new AssertionError("Expected original node " + index);
            current = current.next;
        }
        if (current != null) throw new AssertionError("Unexpected extra nodes or cycle");
    }
}
