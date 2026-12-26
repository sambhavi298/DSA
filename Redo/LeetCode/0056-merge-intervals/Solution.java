import java.util.*;

/*
 * 56. Merge Intervals (Medium)
 *
 * Sort by start. Keep a current interval; if the next one starts at or before the current end, extend the end to the larger of the two, otherwise emit the current one and start a new one.
 *
 * Time O(n log n), space O(n) for the output (plus sort).
 */
class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (x, y) -> Integer.compare(x[0], y[0]));
        List<int[]> out = new ArrayList<>();
        int[] cur = intervals[0];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= cur[1]) {
                cur[1] = Math.max(cur[1], intervals[i][1]);
            } else {
                out.add(cur);
                cur = intervals[i];
            }
        }
        out.add(cur);
        return out.toArray(new int[0][]);
    }
}
