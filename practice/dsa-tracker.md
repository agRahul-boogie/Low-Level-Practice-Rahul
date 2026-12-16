# DSA practice tracker

## Graphs

1. [ ] [Redundant Connection](../src/main/java/org/learn/dsa/graphs/RedundantConnection.java)

Dynamic programming follows Redundant Connection.

## Other pending practice

- [ ] [Non-overlapping Intervals](../src/main/java/org/learn/dsa/arrays/NonOverlappingIntervals.java)

## Completed

- [x] [Koko Eating Bananas](../src/main/java/org/learn/dsa/arrays/KokoEatingBananas.java) — Binary search for the minimum feasible speed with a long hour counter. Verified against brute force.
- [x] [Find First and Last Position](../src/main/java/org/learn/dsa/arrays/FindFirstAndLastPosition.java) — Two binary searches with overflow-safe midpoints. Verified against linear search.
- [x] [Find Peak Element](../src/main/java/org/learn/dsa/arrays/FindPeakElement.java) — Binary search by slope. Verified on 39,364 generated arrays.
- [x] [Network Delay Time](../src/main/java/org/learn/dsa/graphs/NetworkDelayTime.java) — Dijkstra with a min-heap and stale-entry check. Verified against Bellman–Ford.
- [x] [Rotting Oranges](../src/main/java/org/learn/dsa/graphs/RottingOranges.java) — Multi-source BFS with timestamps. Verified against simulation on all 3×3 grids.
- [x] [Course Schedule](../src/main/java/org/learn/dsa/graphs/CourseSchedule.java) — Kahn's algorithm with prerequisite-to-course edges. Verified on all four-course directed graphs.
- [x] [Meeting Rooms II](../src/main/java/org/learn/dsa/arrays/MeetingRoomsII.java) — Sort by start and track the last meeting end per allocated room in a min-heap. Verified against direct overlap counts.
- [x] [Merge Intervals](../src/main/java/org/learn/dsa/arrays/MergeIntervals.java) — Sort by start and merge closed intervals, including shared endpoints. All starter checks pass.
- [x] [Minimum Size Subarray Sum](../src/main/java/org/learn/dsa/arrays/MinimumSizeSubarraySum.java) — Sliding window with a `long` running sum. Overflow regression passes.
- [x] [Min Stack](../src/main/java/org/learn/dsa/stacks/MinStack.java) — Encoded minima using `long` arithmetic. Overflow regression passes.
- [x] [Binary Search](../src/main/java/org/learn/dsa/arrays/BinarySearch.java) — Inclusive bounds and overflow-safe midpoint. Verified against linear search.
- [x] [Search in Rotated Sorted Array](../src/main/java/org/learn/dsa/arrays/SearchRotatedSortedArray.java) — Identify the sorted half and check its bounds. Verified against linear search.
- [x] [Number of Islands](../src/main/java/org/learn/dsa/graphs/NumberOfIslands.java) — BFS with visited cells marked on enqueue. Verified on all binary 4x4 grids.
- [x] [Online Stock Span](../src/main/java/org/learn/dsa/stacks/OnlineStockSpan.java) — Monotonic stack of prices and indices. Verified against brute force.
- [x] [Valid Parentheses](../src/main/java/org/learn/dsa/stacks/ValidParentheses.java) — Stack of unmatched opening brackets. Verified on all bracket strings up to length six.
- [x] [Sliding Window Maximum](../src/main/java/org/learn/dsa/arrays/SlidingWindowMaximum.java) — Monotonic deque of indices. Verified against brute force.

## Backlog

- [ ] [Queue Using Two Stacks](../src/main/java/org/learn/dsa/queues/QueueUsingTwoStacks.java) — Reviewed the solution. Implementation deferred.
