package org.learn.dsa.linkedlists;

import java.util.Arrays;

/**
 * <b>Copy List with Random Pointer</b>
 * <p>Return the head of an independent copy of the entire list. Each node has a value, a next
 * link and a random link. Following next visits all nodes once and ends at null. A random link
 * can point forward, backward, to the same node or to null.
 *
 * <p>The method receives a node. The test data uses [value, randomIndex] to draw the list. Number
 * the nodes from zero in next order. An index of -1 means the random link is null.
 * <pre>
 * Input rows     [[7, -1], [13, 0], [5, 2]]
 * Original       A(7)  → B(13)  → C(5)  → null
 * Copy           A'(7) → B'(13) → C'(5) → null
 *
 * Original random links      Copied random links
 * A → null                   A' → null
 * B → A                      B' → A'
 * C → C                      C' → C'
 * </pre>
 * <p>The printed rows match because the links have the same shape. If you change the value of A
 * after copying, following B'.random must still give the original value 7.
 *
 * <p>For [[4, 1], [4, 0]], create two distinct nodes that point randomly to each other. Preserve
 * the input when the method returns. A null head gives null.
 *
 * <p>Aim for O(n) time. As a follow-up, use O(1) extra space beyond the copied nodes.
 */
public class CopyRandomList {

    public static class Node {
        public int val;
        public Node next, random;

        public Node(int val) {
            this.val = val;
        }
    }

    public static Node copyRandomList(Node head) {
        if(head == null) return head;
        Node temp = head;
        while(temp!=null) {
            Node node = new Node(temp.val);
            node.next = temp.next;
            temp.next = node;
            temp = node.next;
        }
        Node head1 = head.next;
        temp = head;
        while(temp!=null) {
            if(temp.random != null)
                temp.next.random = temp.random.next;
            temp = temp.next.next;
        }

        temp = head;
        while(temp !=null) {
            Node next = temp.next;
            temp.next = next.next;


            temp = temp.next;
            if(temp!=null) {
                next.next = temp.next;
            }
        }
        return head1;
    }

    public static void main(String[] args) {
        check(new int[][]{{7, -1}, {13, 0}, {5, 2}});
        check(new int[][]{{4, 1}, {4, 0}});
        check(new int[][]{});
        System.out.println("All checks passed.");
    }

    private static void check(int[][] rows) {
        Node[] original = new Node[rows.length];
        for (int i = 0; i < rows.length; i++) original[i] = new Node(rows[i][0]);
        for (int i = 0; i < rows.length; i++) {
            if (i > 0) original[i - 1].next = original[i];
            if (rows[i][1] >= 0) original[i].random = original[rows[i][1]];
        }
        Node p = copyRandomList(rows.length == 0 ? null : original[0]);
        Node[] copy = new Node[rows.length];
        for (int i = 0; i < rows.length; i++) {
            if (p == null || p.val != rows[i][0] || Arrays.asList(original).contains(p))
                throw new AssertionError("Expected a new node at " + i);
            copy[i] = p;
            p = p.next;
        }
        if (p != null) throw new AssertionError("Extra nodes");
        for (int i = 0; i < rows.length; i++) {
            int r = rows[i][1];
            if (copy[i].random != (r < 0 ? null : copy[r])) throw new AssertionError("Random link " + i);
            if (original[i].val != rows[i][0] || original[i].random != (r < 0 ? null : original[r])
                    || original[i].next != (i + 1 < rows.length ? original[i + 1] : null))
                throw new AssertionError("Input changed");
        }
    }
}
