package org.learn.dsa.linkedlists;

/**
 * Reverse the nodes from positions left through right in a singly linked list.
 * Positions are 1-based and satisfy 1 <= left <= right <= list length.
 * Rewire the existing nodes and return the possibly changed head.
 *
 * Example: [1, 2, 3, 4, 5] with left = 2 and right = 4 becomes
 * [1, 4, 3, 2, 5]. The nodes outside positions 2 through 4 stay in order.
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
        ListNode prev = null;
        ListNode leftNode;
        ListNode rightNode;
        ListNode temp = head;
        int count=1;
        while(temp!=null) {
           if(count == left) {
               leftNode = temp;
           }
           if(count == right){
               rightNode = temp;

           }
           prev = temp;
           temp = temp.next;
           count++;
        }

        return head;
    }

    public static ListNode reverseLL(ListNode head) {
        if(head == null) return head;
        ListNode curr = head;
        ListNode prev = null;
        ListNode next = head.next;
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
