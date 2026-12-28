import java.util.*;

/*
 * 71. Simplify Path (Medium)
 *
 * Split the path on `/`. Skip empty pieces and `.`. For `..`, pop the last directory if there is one. Otherwise push the name. Join what remains with `/`, or return `/` if the stack is empty.
 *
 * Time O(n), space O(n).
 */
class Solution {
    public String simplifyPath(String path) {
        Deque<String> stack = new ArrayDeque<>();
        for (String part : path.split("/")) {
            if (part.isEmpty() || part.equals(".")) continue;
            if (part.equals("..")) {
                if (!stack.isEmpty()) stack.pop();
            } else {
                stack.push(part);
            }
        }
        if (stack.isEmpty()) return "/";
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = stack.descendingIterator();
        while (it.hasNext()) sb.append('/').append(it.next());
        return sb.toString();
    }
}
