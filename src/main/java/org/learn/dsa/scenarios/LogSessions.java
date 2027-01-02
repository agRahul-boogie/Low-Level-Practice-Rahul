package org.learn.dsa.scenarios;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * <b>Log Sessions</b>
 * <p>An analytics service receives page views in chronological order. Each event is [userId,
 * timestamp] in seconds. Turn these events into sessions for each user. Other users' visits have
 * no effect on when a session ends.
 *
 * <p>Compare each visit with that user's previous visit. A gap greater than timeout starts a new
 * session. A gap equal to timeout stays in the current session. Count repeated events at the same
 * second separately.
 *
 * <p>Return one row [userId, firstVisit, lastVisit, numberOfVisits] per session. Use the actual
 * last visit as the end. Sort the rows by firstVisit, breaking ties by ascending userId.
 * <pre>
 * timeout = 5
 * events  = [[2, 0], [1, 1], [2, 5], [1, 6], [2, 11]]
 *
 * User 2 visits at 0, 5, 11     Gaps 5 and 6     Sessions [0,5] and [11,11]
 * User 1 visits at 1, 6         Gap 5            Session  [1,6]
 *
 * Return [[2, 0, 5, 2], [1, 1, 6, 2], [2, 11, 11, 1]]
 * </pre>
 * <p>User 1 visited at second 6, but user 2 was last seen at second 5. User 2 therefore starts a
 * new session at 11. A single visit has the same start and end time.
 *
 * <p>With timeout 5, one user visiting at 0, 5 and 10 has one session lasting ten seconds because
 * each consecutive gap is allowed. Times and timeout are nonnegative. There are at most 100,000
 * events. Empty input gives an empty result.
 */
public class LogSessions {
    // ChatGPT's solution. Keep the latest session for each user and every session in the result.
    public static int[][] sessions(int[][] events, int timeout) {
        Map<Integer, int[]> latest = new HashMap<>();
        List<int[]> result = new ArrayList<>();

        for (int[] event : events) {
            int userId = event[0];
            int time = event[1];
            int[] session = latest.get(userId);

            // Compare with this user's last visit. At timeout 5, visits at 0, 5 and 10
            // form one session because neither gap exceeds 5.
            if (session == null || time - session[2] > timeout) {
                session = new int[]{userId, time, time, 1};
                latest.put(userId, session);
                result.add(session);
            } else {
                // The map and result share this row. Older sessions keep their own rows.
                session[2] = time;
                session[3]++;
            }
        }

        // Order sessions by start time, breaking ties by user ID.
        result.sort(Comparator.comparingInt((int[] row) -> row[1])
                .thenComparingInt(row -> row[0]));
        return result.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        check(new int[][]{{2, 0}, {1, 1}, {2, 5}, {2, 11}}, 5, new int[][]{{2, 0, 5, 2}, {1, 1, 1, 1}, {2, 11, 11, 1}});
        check(new int[][]{{3, 1}, {1, 1}, {1, 1}}, 0, new int[][]{{1, 1, 1, 2}, {3, 1, 1, 1}});
        check(new int[][]{}, 4, new int[][]{});
        check(new int[][]{{1, 0}, {1, 5}, {1, 10}}, 5, new int[][]{{1, 0, 10, 3}});
        check(new int[][]{{1, 5}, {1, 5}, {1, 6}}, 0, new int[][]{{1, 5, 5, 2}, {1, 6, 6, 1}});
        check(new int[][]{{3, 0}, {3, 2}, {2, 2}, {1, 2}, {3, 6}, {1, 6}}, 2,
                new int[][]{{3, 0, 2, 2}, {1, 2, 2, 1}, {2, 2, 2, 1}, {1, 6, 6, 1}, {3, 6, 6, 1}});
        System.out.println("All checks passed.");
    }

    private static void check(int[][] events, int timeout, int[][] expected) {
        var actual = sessions(events, timeout);
        if (!(Objects.deepEquals(expected, actual))) {
            throw new AssertionError("Expected and actual " + Arrays.deepToString(new Object[]{expected, actual}));
        }
    }
}
