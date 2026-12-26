package org.learn.dsa.design;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Snapshot Array
 *
 * Create a fixed-length integer array initialized to zeros. set changes the live value at
 * a zero-based index. snap records the entire current state and returns its ID. IDs begin
 * at 0 and increase by one per call.
 *
 * <p>get reads the value at the requested index in an existing snapshot. Later writes
 * cannot change earlier snapshots. Multiple writes between snapshots keep only the last
 * value for that snapshot. Indices and snapshot IDs are valid.
 *
 * <p>Each example starts with a fresh instance. Calls within an example share state.
 *
 * <p><b>Worked example</b>
 * <pre>
 * SnapshotArray(3)
 * set(0,5)
 * snap() → 0
 * set(0,6)
 * get(0,0) → 5
 * snap() → 1
 * get(0,1) → 6
 * get(2,1) → 0
 * </pre>
 * The first snapshot records 5 at index 0. A later write of 6 changes only the live array
 * until the next snapshot. Untouched indices remain zero.
 *
 * <p><b>Another case</b>
 * <pre>
 * SnapshotArray(1)
 * set(0,3)
 * set(0,4)
 * snap() → 0
 * snap() → 1
 * get(0,0) → 4
 * get(0,1) → 4
 * </pre>
 */
public class SnapshotArray {
    private record Version(int snapId, int value) {}

    private final Map<Integer, List<Version>> storage = new HashMap<>();
    private int nextSnapId;

    public SnapshotArray(int length) {
        // Indices are valid by contract. Allocate history only when an index is written.
    }

    public void set(int index, int value) {
        List<Version> history = storage.computeIfAbsent(index, key -> new ArrayList<>());
        Version version = new Version(nextSnapId, value);
        int last = history.size() - 1;

        // Only the final write before snap() is visible in that snapshot.
        if (last >= 0 && history.get(last).snapId() == nextSnapId) {
            history.set(last, version);
        } else {
            history.add(version);
        }
    }

    public int snap() {
        return nextSnapId++;
    }

    public int get(int index, int snapId) {
        List<Version> history = storage.get(index);
        if (history == null) return 0;

        // Unchanged indices skip snapshot IDs. Find the last write at or before snapId.
        int low = 0;
        int high = history.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (history.get(mid).snapId() <= snapId) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        // high is -1 when the first write happened after the requested snapshot.
        return high < 0 ? 0 : history.get(high).value();
    }

    public static void main(String[] args) {
        var sample1 = new SnapshotArray(3);
        sample1.set(0,5);
        check(sample1.snap(), 0);
        sample1.set(0,6);
        check(sample1.get(0,0), 5);
        check(sample1.snap(), 1);
        check(sample1.get(0,1), 6);
        check(sample1.get(2,1), 0);
        var sample2 = new SnapshotArray(1);
        sample2.set(0,3);
        sample2.set(0,4);
        check(sample2.snap(), 0);
        check(sample2.snap(), 1);
        check(sample2.get(0,0), 4);
        check(sample2.get(0,1), 4);

        var gaps = new SnapshotArray(2);
        gaps.set(0, 5);
        check(gaps.snap(), 0);
        check(gaps.snap(), 1);
        gaps.set(0, 8);
        gaps.set(0, 9);
        gaps.set(1, 7);
        check(gaps.get(0, 1), 5);
        check(gaps.snap(), 2);
        check(gaps.get(0, 1), 5);
        check(gaps.get(0, 2), 9);
        check(gaps.get(1, 0), 0);
        check(gaps.get(1, 2), 7);
        System.out.println("All checks passed.");
    }

    private static void check(Object actual, Object expected) {
        if (!Objects.equals(actual, expected)) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}
