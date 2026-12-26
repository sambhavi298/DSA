import java.util.*;

/*
 * 57. Insert Interval (Medium)
 *
 * The list is already sorted and disjoint, so make one pass in three phases: copy intervals ending before the new one starts, merge every interval that overlaps it by widening the new interval, then copy the remaining intervals.
 *
 * Time O(n), space O(n) for the output.
 */
class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> out = new ArrayList<>();
        int i = 0, n = intervals.length;
        while (i < n && intervals[i][1] < newInterval[0]) out.add(intervals[i++]);
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        out.add(newInterval);
        while (i < n) out.add(intervals[i++]);
        return out.toArray(new int[0][]);
    }
}
