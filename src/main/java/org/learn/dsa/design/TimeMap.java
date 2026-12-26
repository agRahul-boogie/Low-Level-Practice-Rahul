package org.learn.dsa.design;

import java.util.*;

/**
 * Time Based Key-Value Store
 *
 * Store versions of string values by key. A call to set records a version that becomes
 * visible at its timestamp. Keep older versions available for historical reads.
 *
 * <p>get returns the value for the largest timestamp no later than the query for that key.
 * Return an empty string if the key has no eligible version. Write timestamps strictly
 * increase for each key. Queries can arrive in any order.
 *
 * <p>Each example starts with a fresh instance. Calls within an example share state.
 *
 * <p><b>Worked example</b>
 * <pre>
 * TimeMap()
 * set("a","blue",2)
 * set("a","red",5)
 * get("a",4) → "blue"
 * get("a",5) → "red"
 * get("a",1) → ""
 * </pre>
 * The blue version is still visible at time 4. The red version becomes visible exactly at
 * time 5. A later query about time 1 still returns an empty string.
 *
 * <p><b>Another case</b>
 * <pre>
 * TimeMap()
 * set("x","v",1)
 * get("y",9) → ""
 * get("x",9) → "v"
 * </pre>
 */
public class TimeMap {
    public static class TimeMapEntry {
        String value;
        int timestamp;

        public TimeMapEntry(String value, int ts) {
            this.value = value;
            timestamp = ts;
        }
    }
    private Map<String, List<TimeMapEntry>> map;
    public TimeMap() {
        map = new HashMap<>();// Initialize instance state here.
    }

    public void set(String key, String value, int timestamp) {
        if(!map.containsKey(key)) {
            map.put(key, new ArrayList<>());
        }
        map.get(key).add(new TimeMapEntry(value, timestamp));
    }

    public String get(String key, int timestamp) {
        List<TimeMapEntry> list = map.get(key);
        if(list == null) return "";
        int low = 0;
        int high = list.size()-1;
        String status = "";
        while(low<=high) {
            int mid = (high+low)/2;
            TimeMapEntry timeMapEntry = list.get(mid);
            if(timestamp == timeMapEntry.timestamp) {
                status = timeMapEntry.value;
                break;
            }
            else if(timestamp <=timeMapEntry.timestamp) {
                high = mid-1;
            }
            else {
                low = mid+1;
                status = timeMapEntry.value;
            }
        }
        return status;
    }

    public static void main(String[] args) {
        var sample1 = new TimeMap();
        sample1.set("a","blue",2);
        sample1.set("a","red",5);
        check(sample1.get("a",4), "blue");
        check(sample1.get("a",5), "red");
        check(sample1.get("a",1), "");
        var sample2 = new TimeMap();
        sample2.set("x","v",1);
        check(sample2.get("y",9), "");
        check(sample2.get("x",9), "v");
        System.out.println("All checks passed.");
    }

    private static void check(Object actual, Object expected) {
        if (!Objects.equals(actual, expected)) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}
