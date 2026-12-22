package org.learn.dsa.stacks;

import java.util.Stack;

class Node {
    int value;
    int index;

    public Node(int value, int index) {
        this.index = index;
        this.value = value;
    }
}

/**
 * Prices arrive in chronological order. For each call to next(price), return the number
 * of consecutive days ending today on which the price was at most today's price.
 *
 * <p>Include today in every answer. An earlier day with a higher price ends the span,
 * even if older prices were lower. Equal prices count. The first call always returns 1.
 *
 * <p>Each call supplies one positive integer price. Keep the history needed across
 * calls. Aim for O(n) total time over n calls.
 *
 * <p><b>Worked example</b>
 * <pre>
 * Prices  [100, 80, 60, 70, 60, 75, 85]
 * Spans   [  1,  1,  1,  2,  1,  4,  6]
 * </pre>
 * At 75 the consecutive qualifying prices are 60, 70, 60 and 75. The preceding 80 ends
 * the span. Return each result as soon as its price arrives.
 *
 * <p><b>Another case</b>
 * <pre>
 * Prices  [40, 40, 39]
 * Spans   [ 1,  2,  1]
 * </pre>
 * An equal price extends the span. A lower price after a higher one starts again at 1.
 */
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
