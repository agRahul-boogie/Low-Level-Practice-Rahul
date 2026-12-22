package org.learn.dsa.dp;

import java.util.Arrays;

/**
 * You have a row of matrices to multiply. Find the minimum number of scalar
 * multiplications needed to compute their product. Return that cost as an integer. You
 * never need the entries of the matrices.
 *
 * <p>The array dims describes the sizes. Each adjacent pair gives one matrix, so four
 * numbers describe three matrices. Matrix i has dims[i - 1] rows and dims[i] columns,
 * counting matrices from 1.
 *
 * <p>You may group adjacent matrices with parentheses. You must use every matrix once
 * and keep the original order. For A, B and C, both (AB)C and A(BC) are legal. (AC)B
 * changes the order.
 *
 * <p>Multiplying an a × b matrix by a b × c matrix produces an a × c matrix. Each of its
 * a × c entries takes b multiplications, so the cost is a × b × c. Add the costs of
 * every multiplication in the grouping.
 *
 * <p>The chain contains 1 to 100 matrices. Every dimension is between 1 and 100.
 *
 * <p><b>Worked example</b>
 * <pre>
 * Input    dims = [10, 30, 5, 60]
 * Matrices A = 10 × 30, B = 30 × 5, C = 5 × 60
 *
 * Group A and B first
 *   A × B    costs 10 × 30 × 5 = 1,500    result 10 × 5
 *   (AB) × C costs 10 × 5 × 60 = 3,000    result 10 × 60
 *   Total = 4,500
 *
 * Group B and C first
 *   B × C    costs 30 × 5 × 60  =  9,000  result 30 × 60
 *   A × (BC) costs 10 × 30 × 60 = 18,000  result 10 × 60
 *   Total = 27,000
 *
 * Return 4500
 * </pre>
 * Both groupings give the same final matrix. The 10 × 5 intermediate matrix makes the
 * first grouping cheaper.
 *
 * <p><b>Another case</b>
 * <pre>
 * dims = [10, 20]      → 0
 * dims = [10, 20, 30]  → 6000
 * </pre>
 * The first input describes just one matrix, so no multiplication is needed. The second
 * describes two matrices, with only one possible grouping.
 */
public class MatrixChainMultiplication {
    public static int minCost(int[] dims) {
        throw new UnsupportedOperationException("Implement minCost");
    }

    public static void main(String[] args) {
        check(new int[]{10, 20}, 0);
        check(new int[]{10, 20, 30}, 6000);
        check(new int[]{10, 30, 5, 60}, 4500);
        check(new int[]{10, 5, 30, 2}, 400);
        check(new int[]{5, 5, 5, 5, 5}, 375);
        check(new int[]{40, 20, 30, 10, 30}, 26000);
        System.out.println("All checks passed.");
    }

    private static void check(int[] dims, int expected) {
        int actual = minCost(dims);
        if (actual != expected) {
            throw new AssertionError(Arrays.toString(dims) + " expected " + expected + " but got " + actual);
        }
    }
}
