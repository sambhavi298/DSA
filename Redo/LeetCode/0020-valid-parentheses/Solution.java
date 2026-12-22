import java.util.*;

/*
 * 20. Valid Parentheses (Easy)
 *
 * Push every opening bracket on a stack; when a closing bracket arrives, the top of the stack must be its matching opener. The string is valid only if the stack ends empty.
 *
 * Time O(n), space O(n).
 */
class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(') stack.push(')');
            else if (c == '[') stack.push(']');
            else if (c == '{') stack.push('}');
            else if (stack.isEmpty() || stack.pop() != c) return false;
        }
        return stack.isEmpty();
    }
}
