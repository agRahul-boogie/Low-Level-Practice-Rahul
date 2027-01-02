package org.learn.dsa.scenarios;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/**
 * <b>Meeting Room Calendar</b>
 * <p>Manage one shared room. Each call changes the calendar immediately if it succeeds. A request
 * can be for any time, even earlier than a booking you have already accepted.
 *
 * <p>book(id, start, end) returns true and reserves the room only when the ID is unused and the
 * entire time range is free. A booking occupies the start minute and releases the room exactly at
 * end. Every start precedes its end.
 *
 * <p>cancel(id) returns true and frees the time and ID of an active booking. If the ID is
 * unknown, return false. Every failed operation must leave the calendar unchanged.
 * <pre>
 * Call                  Result    Active bookings after the call
 * book("a", 10, 20)     true      a [10,20)
 * book("b", 20, 30)     true      a [10,20), b [20,30)
 * book("a", 40, 50)     false     a [10,20), b [20,30)
 * cancel("a")           true      b [20,30)
 * book("c", 10, 21)     false     b [20,30)
 * book("c", 10, 20)     true      c [10,20), b [20,30)
 * cancel("a")           false     c [10,20), b [20,30)
 * </pre>
 * <p>The third call fails even though the room is free at 40, because a is still active. After
 * cancellation, c can end at 20. Ending at 21 would overlap the first minute of b. The failed
 * attempt leaves c available for the retry.
 */
public class MeetingRoomCalendar {
    Map<String, Integer> bookingMap = new HashMap<>();
    TreeMap<Integer, Integer> calendar = new TreeMap<>();
    public MeetingRoomCalendar() {
        // Initialize instance state here.
    }

    public boolean book(String id, int start, int end) {
        if(bookingMap.containsKey(id)) {
            return false;
        }
        Integer ceiling = calendar.ceilingKey(start);
        Integer floor = calendar.floorKey(start);
        if((floor == null || calendar.get(floor) <= start) && (ceiling == null || end <= ceiling)) {
            bookingMap.put(id, start);
            calendar.put(start, end);
            return true;
        }
        return false;
    }

    public boolean cancel(String id) {
        if(!bookingMap.containsKey(id)) return false;
        calendar.remove(bookingMap.get(id));
        bookingMap.remove(id);
        return true;
    }

    public static void main(String[] args) {
        var sample1 = new MeetingRoomCalendar();
        check(sample1.book("a",10,20), true);
        check(sample1.book("b",20,30), true);
        check(sample1.cancel("a"), true);
        check(sample1.book("c",10,21), false);
        check(sample1.book("c",10,20), true);
        var sample2 = new MeetingRoomCalendar();
        check(sample2.book("a",1,4), true);
        check(sample2.book("a",5,8), false);
        check(sample2.cancel("a"), true);
        check(sample2.cancel("a"), false);
        check(sample2.book("a",5,8), true);
        System.out.println("All checks passed.");
    }

    private static void check(Object actual, Object expected) {
        if (!Objects.equals(actual, expected)) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}
