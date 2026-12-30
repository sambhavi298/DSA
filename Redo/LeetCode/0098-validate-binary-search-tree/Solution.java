import java.util.*;

/*
 * 98. Validate Binary Search Tree (Medium)
 *
 * The inorder traversal of a valid BST is strictly increasing. So traverse inorder (iteratively) and compare each value to the previous one visited. If any value is not strictly greater than its predecessor, the tree is invalid. Comparing against the previous node, rather than passing min and max bounds, also avoids trouble with `Integer.MIN_VALUE` and `Integer.MAX_VALUE` as node values.
 *
 * Time O(n), space O(h).
 */
class Solution {
    public boolean isValidBST(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur = root, prev = null;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.pop();
            if (prev != null && cur.val <= prev.val) return false;
            prev = cur;
            cur = cur.right;
        }
        return true;
    }
}
