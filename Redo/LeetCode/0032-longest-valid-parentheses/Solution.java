import java.util.*;

/*
 * 32. Longest Valid Parentheses (Hard)
 *
 * Keep a stack of indices, seeded with -1 as a "base" just before the string. For `(` push its index. For `)` pop; if the stack is now empty, this `)` is unmatched, so push its index as the new base; otherwise the valid run ending here has length `i - stack.peek()`.
 *
 * Time O(n), space O(n).
 */
class Solution {
    public int longestValidParentheses(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(-1);
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) stack.push(i);
                else best = Math.max(best, i - stack.peek());
            }
        }
        return best;
    }
}
