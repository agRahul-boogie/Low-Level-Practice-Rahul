package org.learn.dsa.dp;

/**
 * Count the combinations of coins that add up to amount. Denominations are distinct positive
 * integers and can be reused. Different orders of the same coins count as one combination.
 * Assume 0 ≤ amount ≤ 5,000, there are 1 to 300 denominations, and the result fits in an
 * int.
 *
 * <p><strong>Example</strong>
 * <pre>
 * coins = [1, 2, 5], amount = 5  →  4
 * </pre>
 * The combinations are [5], [2, 2, 1], [2, 1, 1, 1] and [1, 1, 1, 1, 1]. Reordering [2, 2,
 * 1] adds no new combination.
 *
 * <p><strong>Another case</strong>
 * <pre>
 * coins = [2], amount = 0  →  1
 * </pre>
 * Choosing no coins is one valid combination. For amount 3 there are zero combinations.
 */
public class CoinChangeII {
    public static int change(int amount, int[] coins) {
        throw new UnsupportedOperationException("Implement change");
    }

    public static void main(String[] args) {
        check(5, new int[]{1,2,5}, 4);
        check(3, new int[]{2}, 0);
        check(0, new int[]{2,5}, 1);
        check(4, new int[]{1,2}, 3);
        check(10, new int[]{10}, 1);
        System.out.println("All checks passed.");
    }

    private static void check(int amount, int[] coins, int expected) {
        int actual = change(amount, coins);
        if (actual != expected) {
            String input = java.util.Arrays.deepToString(new Object[]{amount, coins});
            throw new AssertionError(input + " expected " + expected + " but got " + actual);
        }
    }
}
