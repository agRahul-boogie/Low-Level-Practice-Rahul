package org.learn.dsa.linkedlists;

import java.util.HashMap;
import java.util.Objects;

/**
 * <b>Reverse Nodes in K-Group</b>
 * <p>Starting at the head, divide the list into consecutive groups of k nodes. Reverse the links
 * within each complete group. Keep the groups in their original order. If fewer than k nodes
 * remain at the end, leave those nodes in their original order.
 *
 * <p>Return the new head. Reuse every original node exactly once and keep its value unchanged.
 * The vertical bars below show group boundaries.
 * <pre>
 * k = 3
 * Before    1 → 2 → 3 | 4 → 5 → 6 | 7 → 8
 * After     3 → 2 → 1 | 6 → 5 → 4 | 7 → 8
 * Return    3 → 2 → 1 → 6 → 5 → 4 → 7 → 8 → null
 * </pre>
 * <p>The original node 1 now points to 6. Node 4 points to 7. Reversing 7 and 8 would be wrong
 * because that group has only two nodes.
 *
 * <p>For [1, 2, 3, 4, 5] and k = 2, return [2, 1, 4, 3, 5]. The value of k is positive. A null
 * head, k = 1 or k larger than the list length requires no changes.
 *
 * <p>Aim for O(n) time and O(1) extra space.
 */
public class ReverseNodesInKGroup {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode findKthNode(ListNode node, int k) {
        while(node !=null && k>1) {
            node = node.next;
            k--;
        }
        return node;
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

    public static ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1) return head;
        ListNode start = head;
        ListNode last = null;

        while(true) {
            ListNode kthNode = findKthNode(start, k);
            // kth node null will add condition for this
            if(kthNode == null) {
                if(last != null)
                    last.next = start;
                break;
            }
            else {
                ListNode next = kthNode.next;
                kthNode.next = null;
                ListNode newHead = reverse(start);
                if(last == null) {
                    head = newHead;
                }
                else {
                    last.next = newHead;
                }
                last = start;
                start = next;
            }
        }
        return head;

    }

    public static void main(String[] args) {
        check(list(1, 2, 3, 4, 5), 2, new int[]{2, 1, 4, 3, 5});
        check(list(1, 2, 3, 4, 5), 3, new int[]{3, 2, 1, 4, 5});
        check(list(), 1, new int[]{});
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

    private static void check(ListNode head, int k, int[] expected) {
        var nodes = new HashMap<ListNode, Integer>();
        for (var p = head; p != null; p = p.next) nodes.put(p, p.val);
        ListNode actual = reverseKGroup(head, k);
        for (int value : expected) {
            if (actual == null || actual.val != value) throw new AssertionError("Expected " + value);
            if (!Objects.equals(nodes.remove(actual), value)) throw new AssertionError("Node changed");
            actual = actual.next;
        }
        if (actual != null) throw new AssertionError("Cycle or extra node");
    }
}
