package org.learn.dsa.scenarios;

import java.util.*;

/**
 * Payment Reconciliation
 *
 * A payment provider may deliver a webhook more than once. Each event is
 * [eventId,orderId,signedCents]. A positive amount charges the customer. A negative amount
 * is a refund against the same order. Orders start with zero net charges. Process rows in
 * arrival order and keep the first outcome for every event ID.
 *
 * <p>The first appearance of an ID consumes it even if the request is rejected. Ignore
 * every later appearance of that ID, including conflicting payloads. Accept a refund only
 * if the order has enough unrefunded charges. Never partially apply a refund. A later
 * payment cannot revive a rejected event.
 *
 * <p>Return [netCents,rejectedCount,duplicateCount] across all orders. Ignored duplicates
 * count only as duplicates. All amounts are nonzero and all totals fit in an int. An empty
 * batch is valid.
 *
 * <p><b>Worked example</b>
 * <pre>
 * events = [[1, 7, 100], [1, 7, 100], [2, 7, -110], [3, 7, -40], [2, 7, -10]]
 * Return  [60, 1, 2]
 * </pre>
 * The first payment credits 100. Its retry is ignored. The 110 refund fails, then a 40
 * refund succeeds. Retrying the failed event with a smaller amount also counts as a
 * duplicate.
 *
 * <p><b>Another case</b>
 * <pre>
 * events = [[1, 1, 20], [2, 2, -10], [3, 1, -20]]
 * Return  [0, 1, 0]
 * </pre>
 */
public class PaymentReconciliation {

    public static int[] reconcile(int[][] events) {
        Map<Integer, Integer> orderAmountDetails= new HashMap<>();
        Set<Integer> eventIds = new HashSet<>();
        int[] ans = new int[3];
        for(int[] event: events) {
            int eventId = event[0];
            int orderId = event[1];
            int amount = event[2];
            if(eventIds.contains(eventId)) {
                //ignore event
                ans[2]++;
                continue;
            }
            eventIds.add(eventId);
            if(amount<0 && (!orderAmountDetails.containsKey(orderId) || orderAmountDetails.get(orderId) + amount <0)) {
                ans[1]++;
            }
            else {
                orderAmountDetails.put(orderId, orderAmountDetails.getOrDefault(orderId,0)+ amount);
                ans[0] = ans[0] + amount;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        check(new int[][]{{1, 7, 100}, {1, 7, 100}, {2, 7, -110}, {3, 7, -40}, {2, 7, -10}}, new int[]{60, 1, 2});
        check(new int[][]{{1, 1, 20}, {2, 2, -10}, {3, 1, -20}}, new int[]{0, 1, 0});
        check(new int[][]{}, new int[]{0, 0, 0});
        System.out.println("All checks passed.");
    }

    private static void check(int[][] events, int[] expected) {
        var actual = reconcile(events);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
