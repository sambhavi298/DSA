/*
 * 84. Largest Rectangle in Histogram (Hard)
 *
 * Use a monotonic stack of indices whose bar heights are increasing. When a bar is shorter than the one on top of the stack, the top bar can't extend any further right. Pop it and compute its best rectangle. Its height is the popped bar, its right edge is just before the current index, and its left edge is just after the new stack top (or the array start if the stack is empty). A sentinel height 0 at the end flushes everything left on the stack.
 *
 * Time O(n), since each index is pushed and popped once. Space O(n).
 */
class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length, best = 0;
        int[] stack = new int[n + 1];
        int top = -1;
        for (int i = 0; i <= n; i++) {
            int h = (i == n) ? 0 : heights[i];
            while (top >= 0 && heights[stack[top]] >= h) {
                int height = heights[stack[top--]];
                int left = (top < 0) ? -1 : stack[top];
                best = Math.max(best, height * (i - left - 1));
            }
            stack[++top] = i;
        }
        return best;
    }
}
