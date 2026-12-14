package org.learn.dsa.stacks;

import java.util.Stack;

/**
 * Stock prices arrive one at a time. Each call to next returns the number of
 * consecutive days ending today, including today, whose prices were at most
 * today's price. Prices are positive integers. Aim for O(n) total time over n calls.
 *
 * Example: [100, 80, 60, 70, 60, 75, 85] gives [1, 1, 1, 2, 1, 4, 6].
 */
class Node {
    int value;
    int index;

    public Node(int value, int index) {
        this.index = index;
        this.value = value;
    }
}
public class OnlineStockSpan {

    Stack<Node> st = new Stack<>();
    int i=0;
    public int next(int price) {
        int ans = -1;
        if(st.isEmpty() || st.peek().value > price) {
            st.push(new Node(price,i++));
            ans= 1;
        }
        else{
            while(!st.isEmpty() && st.peek().value <= price) {
                st.pop();
            }
            ans = i - (st.isEmpty()? -1: st.peek().index);
            st.push(new Node(price,i++));
        }
        return ans;
    }

    public static void main(String[] args) {
        check(new int[]{100, 80, 60, 70, 60, 75, 85}, new int[]{1, 1, 1, 2, 1, 4, 6});
        check(new int[]{10, 20, 30, 40}, new int[]{1, 2, 3, 4});
        check(new int[]{40, 30, 20, 10}, new int[]{1, 1, 1, 1});
        check(new int[]{20, 20, 20}, new int[]{1, 2, 3});
        check(new int[]{10, 12, 10, 11, 12}, new int[]{1, 2, 1, 2, 5});
        System.out.println("All checks passed.");
    }

    private static void check(int[] prices, int[] expected) {
        OnlineStockSpan spans = new OnlineStockSpan();
        for (int i = 0; i < prices.length; i++) {
            int actual = spans.next(prices[i]);
            if (actual != expected[i]) {
                throw new AssertionError("Day " + (i + 1) + " at price " + prices[i]
                        + " expected span " + expected[i] + " but got " + actual);
            }
        }
    }
}
